package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for MonthlyDelta endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class MonthlyDeltaTests extends HateoasApiTests {


    /**
     * Verifies retrieving monthly deltas via the REST API with authentication.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testAccountsTotals() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthlyDeltas")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the balance for a specific month and year.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testBalances() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("an", "2018");
        uriParam.put("mois", "2");
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthlyDeltas/search/balance?an={an}&mois={mois}&code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the balance for an edge case month.
     */
    @Test
    public void testEdgeCaseBalances() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("an", "2017");
        uriParam.put("mois", "6");
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthlyDeltas/search/balance?an={an}&mois={mois}&code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies sorting of monthly deltas via the REST API.
     */
    @Test
    public void testSorting() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("page", "1");
        uriParam.put("size", "12");
        uriParam.put("sort", "key.an,DESC");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthlyDeltas?page={page}&size={size}&sort={sort}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }
}
