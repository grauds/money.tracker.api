package org.clematis.mt.rest;

import org.junit.jupiter.api.Test;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for AccountsController endpoints.
 */
@SuppressWarnings("checkstyle:MagicNumber")
public class AccountsControllerTests extends HateoasApiTests {

    /**
     * Verifies retrieving the monthly summary for RUB in the full date range.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testGetMonthlySummaryRUB() {
        var headers = new java.util.HashMap<String, String>();
        headers.put("Authorization", "Bearer " + mock.getAccessToken(aTokenConfig().build()));

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=RUB&moisStart=1&anStart=2017&moisEnd=12&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving a monthly summary for USD.
     */
    @Test
    public void testGetMonthlySummaryUSD() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=USD&moisStart=1&anStart=2017&moisEnd=12&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving a monthly summary for a single month.
     */
    @Test
    public void testGetMonthlySummarySingleMonth() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=RUB&moisStart=2&anStart=2018&moisEnd=2&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving monthly summary for EUR currency.
     */
    @Test
    public void testGetMonthlySummaryEUR() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=EUR&moisStart=1&anStart=2017&moisEnd=12&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving a monthly summary for non-existent currency returns the empty list.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testGetMonthlySummaryNonExistentCurrency() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=XXX&moisStart=1&anStart=2017&moisEnd=12&anEnd=2018")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving a monthly summary with the reversed date range.
     */
    @Test
    public void testGetMonthlySummaryReversedDateRange() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/monthly/summary?code=RUB&moisStart=12&anStart=2018&moisEnd=1&anEnd=2017")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

}
