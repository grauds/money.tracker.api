package org.clematis.mt.dto;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO containing credit summary information.
 */
@Getter
@Setter
@SuppressFBWarnings
public class CreditSummaryDTO {

    private Double totalBorrowed;
    private Double totalIncreased;
    private Double totalWrittenOff;
    private Double totalPaidPrincipal;
    private Double totalPaidInterest;
    private Double remainingBalance;

    public CreditSummaryDTO() {
    }

    public CreditSummaryDTO(Double totalBorrowed, Double totalIncreased,
                            Double totalWrittenOff, Double totalPaidPrincipal,
                            Double totalPaidInterest, Double remainingBalance) {
        this.totalBorrowed = totalBorrowed;
        this.totalIncreased = totalIncreased;
        this.totalWrittenOff = totalWrittenOff;
        this.totalPaidPrincipal = totalPaidPrincipal;
        this.totalPaidInterest = totalPaidInterest;
        this.remainingBalance = remainingBalance;
    }
}
