package org.clematis.mt.rest;

import org.junit.jupiter.api.Test;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for AgentExpenseController endpoints covering branch conditions.
 */
@SuppressWarnings("checkstyle:MultipleStringLiterals")
public class AgentExpenseControllerTests extends HateoasApiTests {

    private static final String ENDPOINT = "/api/agentCommodityGroupExpenses";

    /**
     * Verifies retrieving agent commodity group expenses returns 200 OK with data.
     * Covers the else branch: groups is not empty.
     */
    @Test
    public void testGetAgentCommodityGroupExpensesWithResults() {
        getRestTestClientWithHalSupport()
            .get()
            .uri(ENDPOINT + "?code=RUB&moisStart=1&anStart=2017&moisEnd=12&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$").exists();
    }

    /**
     * Verifies retrieving agent commodity group expenses with non-matching params.
     * Covers if branch: groups.isEmpty() -> returns empty page.
     */
    @Test
    public void testGetAgentCommodityGroupExpensesEmptyResults() {
        getRestTestClientWithHalSupport()
            .get()
            .uri(ENDPOINT + "?code=XXX&moisStart=1&anStart=2099&moisEnd=12&anEnd=2099")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus()
            .isOk()
            .expectBody()
            .jsonPath("$").exists();
    }
}
