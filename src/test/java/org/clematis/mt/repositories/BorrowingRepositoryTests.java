package org.clematis.mt.repositories;

import org.clematis.mt.ClematisMoneyTrackerApplicationTests;
import org.clematis.mt.projections.CreditSummaryProjection;
import org.clematis.mt.repository.BorrowingRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

/**
 * Repository tests for Borrowing data access.
 */
@SuppressWarnings({"checkstyle:MagicNumber", "checkstyle:MultipleStringLiterals"})
public class BorrowingRepositoryTests extends ClematisMoneyTrackerApplicationTests {

    @Autowired
    private BorrowingRepository borrowingRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /** Verifies payment status, generated payments, and multiple payments on one loan. */
    @Test
    @Transactional
    public void testCreditSummaryPaymentRules() {
        Integer sourceId = jdbcTemplate.queryForObject("SELECT FIRST 1 ID FROM BORROWING", Integer.class);
        String code = jdbcTemplate.queryForObject("""
                SELECT MT.CODE FROM BORROWING B JOIN MONEYTYPE MT ON MT.ID = B.MONEYTYPE WHERE B.ID = ?
                """, String.class, sourceId);
        int loanId = jdbcTemplate.queryForObject("SELECT COALESCE(MIN(ID), 0) - 1 FROM BORROWING", Integer.class);
        int paymentId = jdbcTemplate.queryForObject(
                "SELECT COALESCE(MIN(ID), 0) - 10 FROM BORROWINGPAYMENT", Integer.class);
        CreditSummaryProjection before = borrowingRepository.getCreditSummary(code);
        double borrowed = before.getTotalBorrowed();
        double increased = before.getTotalIncreased();
        double paid = before.getTotalPaidPrincipal();
        double writtenOff = before.getTotalWrittenOff();
        double interest = before.getTotalPaidInterest();
        double remaining = before.getRemainingBalance();

        jdbcTemplate.update("""
                INSERT INTO BORROWING (ID, ACCOUNT, AUTOBUILDPAYMENTS, BALANCE, COMM, CREDITDATE, CREDITSUM,
                    MONEYTYPE, NAME, ORGANIZATION, PAYMENTSSTATE, PERIODICITY, USERMT, ISCLOSED,
                    INTERESTBASE, LOCKAUTOCALCPAYMENT)
                SELECT ?, ACCOUNT, 0, 0, COMM, CREDITDATE, 1000, MONEYTYPE, 'summary test', ORGANIZATION,
                    0, PERIODICITY, USERMT, 0, INTERESTBASE, 0 FROM BORROWING WHERE ID = ?
                """, loanId, sourceId);
        addPayment(paymentId, loanId, 1, 1, 100, 10, 200, 999);
        addPayment(paymentId + 1, loanId, 2, 0, 50, 80, 30, 999);
        addPayment(paymentId + 2, loanId, 0, 0, 500, 500, 500, 999);
        addPayment(paymentId + 3, loanId, 1, 0, 20, 0, 0, 999);

        CreditSummaryProjection after = borrowingRepository.getCreditSummary(code);
        Assertions.assertEquals(1000, after.getTotalBorrowed() - borrowed, 0.01);
        Assertions.assertEquals(230, after.getTotalIncreased() - increased, 0.01);
        Assertions.assertEquals(120, after.getTotalPaidPrincipal() - paid, 0.01);
        Assertions.assertEquals(50, after.getTotalWrittenOff() - writtenOff, 0.01);
        Assertions.assertEquals(10, after.getTotalPaidInterest() - interest, 0.01);
        Assertions.assertEquals(1060, after.getRemainingBalance() - remaining, 0.02);
    }

    private void addPayment(int id, int loanId, int status, int generated, double principal,
            double interest, double increase, double totalPaid) {
        jdbcTemplate.update("""
                INSERT INTO BORROWINGPAYMENT (ID, CREDIT, GENERATED, HIDDENINCALENDAR, INDX, PAYMENTDATE,
                    STATUS, PAYMENTTYPE, PRINCIPAL, INTEREST, INCREASE, TOTALPAID)
                VALUES (?, ?, ?, 0, 0, DATE '2020-01-01', ?, 0, ?, ?, ?, ?)
                """, id, loanId, generated, status, principal, interest, increase, totalPaid);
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

        // Verify: remaining = borrowed + increased - writtenOff - paidPrincipal
        double expectedRemaining = result.getTotalBorrowed()
            + result.getTotalIncreased()
            - result.getTotalWrittenOff()
            - result.getTotalPaidPrincipal();
        Assertions.assertEquals(expectedRemaining, result.getRemainingBalance(), 0.01,
            "Remaining balance should equal borrowed + increased - writtenOff - paidPrincipal");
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
