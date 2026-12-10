package org.clematis.mt.repository;

import org.clematis.mt.model.InOutDelta;
import org.clematis.mt.model.InOutDeltaEntry;
import org.clematis.mt.model.InOutDeltaKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;


/**
 * Repository for in/out delta data access with Firebird database queries.
 * Provides methods for retrieving balance deltas between income and expenses by commodity.
 */
@RepositoryRestResource(path = "inOutDeltas", excerptProjection = InOutDeltaEntry.class)
public interface InOutDeltaRepository extends PagingAndSortingRepository<InOutDelta, InOutDeltaKey>,
    CrudRepository<InOutDelta, InOutDeltaKey> {

    /**
     * Retrieves balance deltas between income and expenses for commodities, converted to the specified currency.
     * Results are ordered by delta in descending order.
     *
     * @param code target currency code for conversion
     * @param pageable pagination information
     * @return page of in/out deltas converted to the target currency
     */
    @Query(value = """
        SELECT COMM_ID, SUM(ETOTAL) AS ETOTAL, SUM(ITOTAL) AS ITOTAL,
               ROUND(SUM(DELTA), 2) AS DELTA,
               MID, MCODE
        FROM
            (SELECT COMM_ID, ETOTAL, ITOTAL,
               DELTA * (SELECT * FROM CROSS_RATE_2(:code, MCODE)) AS DELTA,
               M.ID as MID, M.CODE AS MCODE
             FROM IN_OUT_DELTA as IOD
             LEFT JOIN MONEYTYPE M on M.CODE=:code WHERE IOD.EXPENCES = 1 AND IOD.INCOMES = 1
            )
            AS A GROUP BY COMM_ID, MID, MCODE ORDER BY DELTA DESC
        """,
        countQuery = """
        SELECT COUNT(DISTINCT COMM_ID)
            FROM IN_OUT_DELTA as IOD
            LEFT JOIN MONEYTYPE M on M.CODE=:code
        WHERE IOD.EXPENCES = 1 AND IOD.INCOMES = 1
        """,  nativeQuery = true)
    @RestResource(path = "code")
    Page<InOutDelta> getDeltas(@Param(value = "code") String code, Pageable pageable);
}
