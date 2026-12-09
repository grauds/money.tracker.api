package org.clematis.mt.repository;

import org.clematis.mt.model.Borrowing;
import org.clematis.mt.projections.CreditSummaryProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Repository for Borrowing data access.
 */
@RepositoryRestResource(path = "borrowings")
public interface BorrowingRepository
    extends PagingAndSortingAndFilteringByNameRepository<Borrowing, Integer> {

    /**
     * Get summary of all credits converted to the specified currency.
     * Credit sums are converted using the exchange rate on the credit date,
     * payment sums (principal, interest, increase) are converted using the exchange rate on the payment date.
     * <p>
     * Only payments with STATUS in (1, 2) are included:
     *   - STATUS = 1 (paid): PRINCIPAL reduces the loan body, INTEREST is counted as interest paid
     *   - STATUS = 2 (written off): PRINCIPAL reduces the loan body, no interest counted
     * <p>
     * INCREASE adds to the loan body.
     *
     * @param code target currency code (e.g. "RUB", "USD")
     */
    @Query(value = """
        SELECT
         COALESCE(ROUND(SUM(T.BORROWED), 2), 0) AS totalBorrowed,
         COALESCE(ROUND(SUM(T.INCREASED), 2), 0) AS totalIncreased,
         COALESCE(ROUND(SUM(T.WRITTEN_OFF), 2), 0) AS totalWrittenOff,
         COALESCE(ROUND(SUM(T.PAID_PRINCIPAL), 2), 0) AS totalPaidPrincipal,
         COALESCE(ROUND(SUM(T.PAID_INTEREST), 2), 0) AS totalPaidInterest,
         COALESCE(ROUND(SUM(T.CURRENT_BALANCE), 2), 0) AS remainingBalance
        FROM (
         /* 1. Выдачи: группируем по валюте и дате выдачи */
         SELECT
             G1.SUM_BORROWED / (SELECT * FROM CROSS_RATE_2(G1.CODE, :code, G1.OP_DATE)) AS BORROWED,
             0 AS INCREASED,
             0 AS WRITTEN_OFF,
             0 AS PAID_PRINCIPAL,
             0 AS PAID_INTEREST,
             0 AS CURRENT_BALANCE
         FROM (
             SELECT MT.CODE, B.CREDITDATE AS OP_DATE, SUM(B.CREDITSUM) AS SUM_BORROWED
             FROM BORROWING B
             JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
             GROUP BY MT.CODE, B.CREDITDATE
         ) G1
        
         UNION ALL
        
         /* 2. Платежи и увеличения: группируем по валюте и дате платежа */
         SELECT
             0,
             G2.SUM_INC / (SELECT * FROM CROSS_RATE_2(G2.CODE, :code, G2.OP_DATE)),
             G2.SUM_WOFF / (SELECT * FROM CROSS_RATE_2(G2.CODE, :code, G2.OP_DATE)),
             G2.SUM_PRIN / (SELECT * FROM CROSS_RATE_2(G2.CODE, :code, G2.OP_DATE)),
             G2.SUM_INT / (SELECT * FROM CROSS_RATE_2(G2.CODE, :code, G2.OP_DATE)),
             0
         FROM (
             SELECT
                 MT.CODE,
                 BP.PAYMENTDATE AS OP_DATE,
                 SUM(COALESCE(BP.INCREASE, 0)) AS SUM_INC,
                 SUM(CASE WHEN BP.STATUS = 2 THEN COALESCE(BP.PRINCIPAL, 0) ELSE 0 END) AS SUM_WOFF,
                 SUM(CASE WHEN BP.STATUS = 1 THEN COALESCE(BP.PRINCIPAL, 0) ELSE 0 END) AS SUM_PRIN,
                 SUM(CASE WHEN BP.STATUS = 1 THEN COALESCE(BP.INTEREST, 0) ELSE 0 END) AS SUM_INT
             FROM BORROWINGPAYMENT BP
             JOIN BORROWING B ON B.ID = BP.CREDIT
             JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
             WHERE BP.STATUS IN (1, 2)
             GROUP BY MT.CODE, BP.PAYMENTDATE
         ) G2
        
         UNION ALL
        
         /* 3. Остаток по выдачам: один вызов процедуры на одну валюту */
         SELECT
             0, 0, 0, 0, 0,
             G3.SUM_CRED / (SELECT * FROM CROSS_RATE_2(G3.CODE, :code, CURRENT_DATE))
         FROM (
             SELECT MT.CODE, SUM(B.CREDITSUM) AS SUM_CRED
             FROM BORROWING B
             JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
             GROUP BY MT.CODE
         ) G3
        
         UNION ALL
        
         /* 4. Остаток по платежам: один вызов процедуры на одну валюту */
         SELECT
             0, 0, 0, 0, 0,
             G4.NET_FLOW / (SELECT * FROM CROSS_RATE_2(G4.CODE, :code, CURRENT_DATE))
         FROM (
             SELECT
                 MT.CODE,
                 SUM(COALESCE(BP.INCREASE, 0) - COALESCE(BP.PRINCIPAL, 0)) AS NET_FLOW
             FROM BORROWINGPAYMENT BP
             JOIN BORROWING B ON B.ID = BP.CREDIT
             JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
             WHERE BP.STATUS IN (1, 2)
             GROUP BY MT.CODE
         ) G4
        ) T        
        """, nativeQuery = true)
    CreditSummaryProjection getCreditSummary(@Param("code") String code);
}
