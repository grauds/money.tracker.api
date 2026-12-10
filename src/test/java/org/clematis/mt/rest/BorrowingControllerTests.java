package org.clematis.mt.rest;

import java.util.List;

import org.clematis.mt.dto.CreditSummaryDTO;
import org.clematis.mt.projections.CreditSummaryProjection;
import org.clematis.mt.repository.BorrowingRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for BorrowingController endpoints.
 */
@SuppressWarnings({ "checkstyle:MagicNumber", "checkstyle:MultipleStringLiterals" })
@AutoConfigureRestTestClient
public class BorrowingControllerTests extends HateoasApiTests {

    @Autowired
    private BorrowingRepository borrowingRepository;

    /**
     * Verifies that the credit summary endpoint returns HTTP 200 OK for RUB.
     */
    @Test
    public void testGetCreditSummaryReturnsOk() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/borrowing/summary?code=RUB")
            .headers(h -> {
                h.setBearerAuth(mock.getAccessToken(aTokenConfig().build()));
                h.setAccept(List.of(MediaTypes.HAL_JSON));
            })
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies that the credit summary response contains at least one entry for RUB.
     */
    @Test
    public void testGetCreditSummaryHasEntries() {
        var body = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/borrowing/summary?code=RUB")
            .headers(h -> {
                h.setBearerAuth(mock.getAccessToken(aTokenConfig().build()));
                h.setAccept(List.of(MediaTypes.HAL_JSON));
            })
            .exchange()
            .expectStatus().isOk()
            .expectBody(CollectionModel.class)
            .returnResult()
            .getResponseBody();

        Assertions.assertNotNull(body);
        Assertions.assertEquals(1, body.getContent().size(), "Credit summary should have one entry");
    }

    /**
     * Verifies that the credit summary DTO contains valid numeric values for RUB.
     */
    @Test
    public void testGetCreditSummaryValidValues() {
        var body = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/borrowing/summary?code=RUB")
            .headers(h -> {
                h.setBearerAuth(mock.getAccessToken(aTokenConfig().build()));
                h.setAccept(List.of(MediaTypes.HAL_JSON));
            })
            .exchange()
            .expectStatus().isOk()
            .expectBody(new ParameterizedTypeReference<CollectionModel<CreditSummaryDTO>>() {})
            .returnResult()
            .getResponseBody();

        Assertions.assertNotNull(body);
        Assertions.assertEquals(1, body.getContent().size());

        CreditSummaryDTO dto = body.getContent().iterator().next();

        // Total borrowed should be non-negative
        Assertions.assertNotNull(dto.getTotalBorrowed());
        Assertions.assertTrue(dto.getTotalBorrowed() >= 0, "Total borrowed should be non-negative");

        // Total increased should be non-negative
        Assertions.assertTrue(dto.getTotalIncreased() >= 0, "Total increased should be non-negative");

        // Total written off should be non-negative
        Assertions.assertTrue(dto.getTotalWrittenOff() >= 0, "Total written off should be non-negative");

        // Total paid principal should be non-negative
        Assertions.assertTrue(dto.getTotalPaidPrincipal() >= 0, "Total paid principal should be non-negative");

        // Total paid interest should be non-negative
        Assertions.assertTrue(dto.getTotalPaidInterest() >= 0, "Total paid interest should be non-negative");

        // Remaining balance should be non-negative
        Assertions.assertTrue(dto.getRemainingBalance() >= 0, "Remaining balance should be non-negative");

        CreditSummaryProjection expected = borrowingRepository.getCreditSummary("RUB");
        Assertions.assertEquals(expected.getTotalBorrowed(), dto.getTotalBorrowed());
        Assertions.assertEquals(expected.getTotalIncreased(), dto.getTotalIncreased());
        Assertions.assertEquals(expected.getTotalWrittenOff(), dto.getTotalWrittenOff());
        Assertions.assertEquals(expected.getTotalPaidPrincipal(), dto.getTotalPaidPrincipal());
        Assertions.assertEquals(expected.getTotalPaidInterest(), dto.getTotalPaidInterest());
        Assertions.assertEquals(expected.getRemainingBalance(), dto.getRemainingBalance());
    }

    /**
     * Verifies that the credit summary response returns valid structure for RUB.
     */
    @Test
    public void testGetCreditSummaryStructure() {
        var body = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/borrowing/summary?code=RUB")
            .headers(h -> {
                h.setBearerAuth(mock.getAccessToken(aTokenConfig().build()));
                h.setAccept(List.of(MediaTypes.HAL_JSON));
            })
            .exchange()
            .expectStatus().isOk()
            .expectBody(new ParameterizedTypeReference<CollectionModel<CreditSummaryDTO>>() {})
            .returnResult()
            .getResponseBody();

        Assertions.assertNotNull(body);
        Assertions.assertEquals(1, body.getContent().size());
        Assertions.assertTrue(body.hasLink("self"));

        CreditSummaryDTO dto = body.getContent().iterator().next();

        // All fields should be present
        Assertions.assertNotNull(dto.getTotalBorrowed());
        Assertions.assertNotNull(dto.getTotalIncreased());
        Assertions.assertNotNull(dto.getTotalWrittenOff());
        Assertions.assertNotNull(dto.getTotalPaidPrincipal());
        Assertions.assertNotNull(dto.getTotalPaidInterest());
        Assertions.assertNotNull(dto.getRemainingBalance());
    }
}
