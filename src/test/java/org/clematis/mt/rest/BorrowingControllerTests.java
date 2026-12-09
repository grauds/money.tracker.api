package org.clematis.mt.rest;

import java.util.List;

import org.clematis.mt.dto.CreditSummaryDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for BorrowingController endpoints.
 */
@SuppressWarnings({"checkstyle:MagicNumber", "checkstyle:MultipleStringLiterals"})
public class BorrowingControllerTests extends HateoasApiTests {

    /**
     * Verifies that the credit summary endpoint returns HTTP 200 OK for RUB.
     */
    @Test
    public void testGetCreditSummaryReturnsOk() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer "
            + mock.getAccessToken(aTokenConfig().build()));

        ResponseEntity<List<CreditSummaryDTO>> response = getRestTemplateWithHalMessageConverter()
            .exchange("/api/borrowing/summary?code=RUB", HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<>() {});

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    /**
     * Verifies that the credit summary response contains at least one entry for RUB.
     */
    @Test
    public void testGetCreditSummaryHasEntries() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer "
            + mock.getAccessToken(aTokenConfig().build()));

        ResponseEntity<List<CreditSummaryDTO>> response = getRestTemplateWithHalMessageConverter()
            .exchange("/api/borrowing/summary?code=RUB", HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<>() {});

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        List<CreditSummaryDTO> body = response.getBody();
        Assertions.assertNotNull(body);
        Assertions.assertFalse(body.isEmpty(), "Credit summary should have at least one entry");
    }

    /**
     * Verifies that the credit summary DTO contains valid numeric values for RUB.
     */
    @Test
    public void testGetCreditSummaryValidValues() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer "
            + mock.getAccessToken(aTokenConfig().build()));

        ResponseEntity<List<CreditSummaryDTO>> response = getRestTemplateWithHalMessageConverter()
            .exchange("/api/borrowing/summary?code=RUB", HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<>() {});

        List<CreditSummaryDTO> body = response.getBody();
        Assertions.assertNotNull(body);
        Assertions.assertFalse(body.isEmpty());

        CreditSummaryDTO dto = body.get(0);

        // Total borrowed should be non-negative
        Assertions.assertNotNull(dto.getTotalBorrowed());
        Assertions.assertTrue(dto.getTotalBorrowed() >= 0,
            "Total borrowed should be non-negative");

        // Total increased should be non-negative
        Assertions.assertTrue(dto.getTotalIncreased() >= 0,
            "Total increased should be non-negative");

        // Total written off should be non-negative
        Assertions.assertTrue(dto.getTotalWrittenOff() >= 0,
            "Total written off should be non-negative");

        // Total paid principal should be non-negative
        Assertions.assertTrue(dto.getTotalPaidPrincipal() >= 0,
            "Total paid principal should be non-negative");

        // Total paid interest should be non-negative
        Assertions.assertTrue(dto.getTotalPaidInterest() >= 0,
            "Total paid interest should be non-negative");

        // Remaining balance should be non-negative
        Assertions.assertTrue(dto.getRemainingBalance() >= 0,
            "Remaining balance should be non-negative");

        // Verify: remaining = borrowed + increased - writtenOff - paidPrincipal
        double expectedRemaining = dto.getTotalBorrowed()
            + dto.getTotalIncreased()
            - dto.getTotalWrittenOff()
            - dto.getTotalPaidPrincipal();
        Assertions.assertEquals(expectedRemaining, dto.getRemainingBalance(), 0.01,
            "Remaining balance should equal borrowed + increased - writtenOff - paidPrincipal");
    }

    /**
     * Verifies that the credit summary response returns valid structure for RUB.
     */
    @Test
    public void testGetCreditSummaryStructure() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer "
            + mock.getAccessToken(aTokenConfig().build()));

        ResponseEntity<List<CreditSummaryDTO>> response = getRestTemplateWithHalMessageConverter()
            .exchange("/api/borrowing/summary?code=RUB", HttpMethod.GET,
                new HttpEntity<>(headers),
                new ParameterizedTypeReference<>() {});

        List<CreditSummaryDTO> body = response.getBody();
        Assertions.assertNotNull(body);
        Assertions.assertFalse(body.isEmpty());

        CreditSummaryDTO dto = body.get(0);

        // All fields should be present
        Assertions.assertNotNull(dto.getTotalBorrowed());
        Assertions.assertNotNull(dto.getTotalIncreased());
        Assertions.assertNotNull(dto.getTotalWrittenOff());
        Assertions.assertNotNull(dto.getTotalPaidPrincipal());
        Assertions.assertNotNull(dto.getTotalPaidInterest());
        Assertions.assertNotNull(dto.getRemainingBalance());
    }
}
