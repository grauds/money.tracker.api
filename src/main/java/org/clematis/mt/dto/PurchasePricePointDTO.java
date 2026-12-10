package org.clematis.mt.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO representing a purchase price point for a commodity.
 * Contains price information along with the tradeplace (organization) details.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuppressFBWarnings
public class PurchasePricePointDTO {

    private String tradeplaceName;

    private Integer tradeplaceId;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDate transferDate;

    private Double price;

    private String currencyCode;
}
