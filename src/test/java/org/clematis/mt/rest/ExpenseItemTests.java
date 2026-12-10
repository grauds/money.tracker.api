package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for ExpenseItem endpoints.
 */
@AutoConfigureRestTestClient
public class ExpenseItemTests extends HateoasApiTests {

    /**
     * Verifies retrieving expense items via the REST API with authentication and pagination.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testExpenseItems() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("page", "1");
        uriParam.put("size", "12");
        uriParam.put("sort", "name,DESC");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenseItems?page={page}&size={size}&sort={sort}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies retrieving expense items filtered by commodity ID.
     */
    @Test
    public void testCommodityExpenseItems() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenseItems/search/commodity?id=258")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }
/*
    @Test
    public void testExpenseItemsCount() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenseItems/count")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }*/

    /**
     * Verifies retrieving the commodity expense total via the REST API.
     */
    @Test
    public void testCommodityTotalSum() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenseItems/search/sumCommodityExpenses?id=258&moneyCode=RUB")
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
            .uri("/api/expenseItems/search/sumCommodityQuantity?id=258")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }


    /**
     * Verifies retrieving the commodity group expense total via the REST API.
     */
    @Test
    public void testCommodityGroupTotalSum() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenseItems/search/sumCommodityGroupExpenses?id=287&moneyCode=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies handling of invalid date ranges for agent/commodity group expenses.
     */
    @Test
    public void testAgentCommodityGroupTotalSumInvalidDates() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("moisStart", "1");
        uriParam.put("anStart", "2020");
        uriParam.put("moisEnd", "1");
        uriParam.put("anEnd", "2022");
        uriParam.put("code", "RUB");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/agentCommodityGroupExpenses"
                + "?code={code}&moisStart={moisStart}&anStart={anStart}&moisEnd={moisEnd}&anEnd={anEnd}", uriParam
            )
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus()
            .isOk();
    }
}
