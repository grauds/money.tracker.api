package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for IncomeItem endpoints.
 */
@AutoConfigureRestTestClient
public class IncomeItemTests extends HateoasApiTests {

    /**
     * Verifies retrieving income items via the REST API with authentication and pagination.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testIncomeItems() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("page", "1");
        uriParam.put("size", "12");
        uriParam.put("sort", "name,DESC");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeItems?page={page}&size={size}&sort={sort}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies retrieving income items filtered by commodity ID.
     */
    @Test
    public void testCommodityIncomeItems() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeItems/search/commodity?id=654")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies retrieving the commodity income total via the REST API.
     */
    @Test
    public void testCommodityTotalSum() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeItems/search/sumCommodityIncome?id=654&moneyCode=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the commodity quantity total via the REST API.
     */
    @Test
    public void testCommodityTotalQty() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeItems/search/sumCommodityQuantity?id=654")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the commodity group income total via the REST API.
     */
    @Test
    public void testCommodityGroupTotalSum() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeItems/search/sumCommodityGroupIncome?id=278&moneyCode=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving the income monthly report via the REST API.
     */
    @Test
    public void testIncomeIncomeItems() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("moisStart", "1");
        uriParam.put("anStart", "2010");
        uriParam.put("moisEnd", "1");
        uriParam.put("anEnd", "2022");
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/incomeMonthly/search/report?code={code}"
                + "&moisStart={moisStart}&anStart={anStart}&moisEnd={moisEnd}&anEnd={anEnd}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }
}
