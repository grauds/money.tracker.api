package org.clematis.mt.web;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.clematis.mt.dto.CreditSummaryDTO;
import org.clematis.mt.projections.CreditSummaryProjection;
import org.clematis.mt.repository.BorrowingRepository;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for borrowing/credit operations.
 */
@RestController
public class BorrowingController {

    private final BorrowingRepository borrowingRepository;

    public BorrowingController(BorrowingRepository borrowingRepository) {
        this.borrowingRepository = borrowingRepository;
    }

    /**
     * Get summary of all credits converted to the specified currency.
     * Credit sums are converted using the exchange rate on the credit date,
     * payment sums (principal, interest, increase) are converted using the exchange rate on the payment date.
     */
    @GetMapping("/api/borrowing/summary")
    @ResponseBody
    public ResponseEntity<CollectionModel<CreditSummaryDTO>> getCreditSummary(
            @RequestParam("code") String code,
            HttpServletRequest request) {

        String requestUrl = request.getRequestURL().toString();

        CreditSummaryProjection projection = borrowingRepository.getCreditSummary(code);
        CreditSummaryDTO dto = toDto(projection);

        String fullSelfUrl = requestUrl + "?" + request.getQueryString();
        return ResponseEntity.ok(CollectionModel.of(List.of(dto), Link.of(fullSelfUrl).withSelfRel()));
    }

    private CreditSummaryDTO toDto(CreditSummaryProjection projection) {
        return new CreditSummaryDTO(
                projection.getTotalBorrowed(),
                projection.getTotalIncreased(),
                projection.getTotalWrittenOff(),
                projection.getTotalPaidPrincipal(),
                projection.getTotalPaidInterest(),
                projection.getRemainingBalance()
        );
    }
}
