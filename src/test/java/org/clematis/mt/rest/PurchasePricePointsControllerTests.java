package org.clematis.mt.rest;

import java.util.List;

import org.clematis.mt.dto.PurchasePricePointDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.core.ParameterizedTypeReference;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for PurchasePricePoints controller endpoints.
 */
@SuppressWarnings("checkstyle:MultipleStringLiterals")
@AutoConfigureRestTestClient
public class PurchasePricePointsControllerTests extends HateoasApiTests {

    /**
     * Verifies retrieving purchase price points for an existing commodity.
     */
    @Test
    public void testGetPurchasePricePoints() {
        var body = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodities/258/purchasePricePoints")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(List.class)
            .returnResult()
            .getResponseBody();

        Assertions.assertNotNull(body);
    }

    /**
     * Verifies retrieving purchase price points returns correct structure.
     */
    @Test
    public void testGetPurchasePricePointsStructure() {
        List<PurchasePricePointDTO> body = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodities/258/purchasePricePoints")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(new ParameterizedTypeReference<List<PurchasePricePointDTO>>() {})
            .returnResult()
            .getResponseBody();

        Assertions.assertNotNull(body);

        for (PurchasePricePointDTO dto : body) {
            Assertions.assertNotNull(dto.getTradeplaceName());
            Assertions.assertNotNull(dto.getTradeplaceId());
            Assertions.assertNotNull(dto.getTransferDate());
            Assertions.assertNotNull(dto.getPrice());
        }
    }

    /**
     * Verifies retrieving purchase price points returns 404 for non-existent commodity.
     */
    @Test
    public void testGetPurchasePricePointsNotFound() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodities/999999/purchasePricePoints")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isNotFound();
    }
}
