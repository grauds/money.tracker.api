package org.clematis.mt.repositories;

import org.clematis.mt.ClematisMoneyTrackerApplicationTests;
import org.clematis.mt.projections.CreditSummaryProjection;
import org.clematis.mt.repository.BorrowingRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Repository tests for Borrowing data access.
 */
@SuppressWarnings({"checkstyle:MagicNumber", "checkstyle:MultipleStringLiterals"})
public class BorrowingRepositoryTests extends ClematisMoneyTrackerApplicationTests {

    @Autowired
    private BorrowingRepository borrowingRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /** Verifies the summary against the loans and payments in the test database. */
    @Test
    public void testCreditSummaryPaymentRules() {
        double[] expected = new double[6];
        int loans = jdbcTemplate.query("""
                SELECT B.CREDITSUM,
                    (SELECT * FROM CROSS_RATE_2(MT.CODE, 'RUB', B.CREDITDATE)) AS HISTORICAL_RATE,
                    (SELECT * FROM CROSS_RATE_2(MT.CODE, 'RUB', CURRENT_DATE)) AS CURRENT_RATE
                FROM BORROWING B JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
                """, rs -> {
                    int count = 0;
                    while (rs.next()) {
                        expected[0] += rs.getDouble("CREDITSUM") / rs.getDouble("HISTORICAL_RATE");
                        expected[5] += rs.getDouble("CREDITSUM") / rs.getDouble("CURRENT_RATE");
                        count++;
                    }
                    return count;
                });
        int payments = jdbcTemplate.query("""
                SELECT BP.STATUS, BP.PRINCIPAL, BP.INTEREST, BP.INCREASE,
                    (SELECT * FROM CROSS_RATE_2(MT.CODE, 'RUB', BP.PAYMENTDATE)) AS HISTORICAL_RATE,
                    (SELECT * FROM CROSS_RATE_2(MT.CODE, 'RUB', CURRENT_DATE)) AS CURRENT_RATE
                FROM BORROWINGPAYMENT BP JOIN BORROWING B ON B.ID = BP.CREDIT
                JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE
                """, rs -> {
                    int count = 0;
                    while (rs.next()) {
                        int status = rs.getInt("STATUS");
                        if (status == 1 || status == 2) {
                            double principal = rs.getDouble("PRINCIPAL");
                            double increase = rs.getDouble("INCREASE");
                            double rate = rs.getDouble("HISTORICAL_RATE");
                            expected[1] += increase / rate;
                            expected[status == 1 ? 3 : 2] += principal / rate;
                            if (status == 1) {
                                expected[4] += rs.getDouble("INTEREST") / rate;
                            }
                            expected[5] += (increase - principal) / rs.getDouble("CURRENT_RATE");
                            count++;
                        }
                    }
                    return count;
                });
        Assertions.assertTrue(loans > 0, "Test database should contain loans");
        Assertions.assertTrue(payments > 0, "Test database should contain completed payments");
        CreditSummaryProjection result = borrowingRepository.getCreditSummary("RUB");
        Assertions.assertEquals(expected[0], result.getTotalBorrowed(), 0.01);
        Assertions.assertEquals(expected[1], result.getTotalIncreased(), 0.01);
        Assertions.assertEquals(expected[2], result.getTotalWrittenOff(), 0.01);
        Assertions.assertEquals(expected[3], result.getTotalPaidPrincipal(), 0.01);
        Assertions.assertEquals(expected[4], result.getTotalPaidInterest(), 0.01);
        Assertions.assertEquals(expected[5], result.getRemainingBalance(), 0.01);
    }

    /**
     * Verifies that the credit summary query returns a non-null result for RUB.
     */
    @Test
    public void testGetCreditSummaryNotNull() {
        CreditSummaryProjection result = borrowingRepository.getCreditSummary("RUB");
        Assertions.assertNotNull(result, "Credit summary should not be null");
    }

    /**
     * Verifies that the credit summary returns valid numeric values for RUB.
     */
    @Test
    public void testGetCreditSummaryValues() {
        CreditSummaryProjection result = borrowingRepository.getCreditSummary("RUB");

        Assertions.assertNotNull(result.getTotalBorrowed());
        Assertions.assertNotNull(result.getTotalIncreased());
        Assertions.assertNotNull(result.getTotalWrittenOff());
        Assertions.assertNotNull(result.getTotalPaidPrincipal());
        Assertions.assertNotNull(result.getTotalPaidInterest());
        Assertions.assertNotNull(result.getRemainingBalance());

        // Total borrowed should be non-negative
        Assertions.assertTrue(result.getTotalBorrowed() >= 0,
            "Total borrowed should be non-negative");

        // Total increased should be non-negative
        Assertions.assertTrue(result.getTotalIncreased() >= 0,
            "Total increased should be non-negative");

        // Total written off should be non-negative
        Assertions.assertTrue(result.getTotalWrittenOff() >= 0,
            "Total written off should be non-negative");

        // Total paid principal should be non-negative
        Assertions.assertTrue(result.getTotalPaidPrincipal() >= 0,
            "Total paid principal should be non-negative");

        // Total paid interest should be non-negative
        Assertions.assertTrue(result.getTotalPaidInterest() >= 0,
            "Total paid interest should be non-negative");

        // Remaining balance should be non-negative
        Assertions.assertTrue(result.getRemainingBalance() >= 0,
            "Remaining balance should be non-negative");

    }

    /**
     * Verifies that paid interest is non-negative for RUB.
     */
    @Test
    public void testGetCreditSummaryInterestNonNegative() {
        CreditSummaryProjection result = borrowingRepository.getCreditSummary("RUB");

        Assertions.assertTrue(result.getTotalPaidInterest() >= 0,
            "Total paid interest should be non-negative");
    }

    /**
     * Verifies that remaining balance is non-negative for RUB.
     */
    @Test
    public void testGetCreditSummaryRemainingBalanceNonNegative() {
        CreditSummaryProjection result = borrowingRepository.getCreditSummary("RUB");

        Assertions.assertTrue(result.getRemainingBalance() >= 0,
            "Remaining balance should be non-negative");
    }
}
