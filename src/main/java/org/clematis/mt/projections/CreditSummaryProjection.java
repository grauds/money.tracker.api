package org.clematis.mt.projections;

/**
 * Projection for credit summary query results.
 */
public interface CreditSummaryProjection {

    Double getTotalBorrowed();

    Double getTotalIncreased();

    Double getTotalWrittenOff();

    Double getTotalPaidPrincipal();

    Double getTotalPaidInterest();

    Double getRemainingBalance();
}
