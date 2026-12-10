package org.clematis.mt.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO containing credit summary information.
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditSummaryDTO {

    private Double totalBorrowed;
    private Double totalIncreased;
    private Double totalWrittenOff;
    private Double totalPaidPrincipal;
    private Double totalPaidInterest;
    private Double remainingBalance;
}
