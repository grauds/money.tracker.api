package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for MoneyExchange endpoints.
 */
@AutoConfigureRestTestClient
public class MoneyExchangeTests extends HateoasApiTests {

    /**
     * Verifies retrieving the average exchange rate via the REST API.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testAverageExhangeRate() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("source", "USD");
        uriParam.put("dest", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/exchange/search/average?source={source}&dest={dest}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving all money exchange records via the REST API.
     */
    @Test
    public void testAllFields() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/exchange")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies retrieving the money exchange report via the REST API.
     */
    @Test
    public void testExchangeReport() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("source", "USD");
        uriParam.put("dest", "RUB");

        // do not put DTO interface here, it will fail to be constructed
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/exchange/search/report?source={source}&dest={dest}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }
}
