package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for AccountTotals endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class AccountsTotalsTests extends HateoasApiTests {

    /**
     * Verifies retrieving account totals via the REST API with authentication.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testAccountsTotals() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountsTotals")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving account totals filtered by currency code.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testTotalsBalanceInCode() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountsTotals/search/code?code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the total balance for a specific currency.
     */
    @Test
    public void testBalanceInCode() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountsTotals/search/balance?code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the historical balance for a specific currency and number of days.
     */
    @Test
    public void testBalanceHistoryInCode() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("code", "RUB");
        uriParam.put("days", "14");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountsTotals/search/balanceHistory?code={code}&days={days}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }
}
