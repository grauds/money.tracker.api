package org.clematis.mt.rest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for IncomeExpenseController endpoints.
 */
@SuppressWarnings({ "checkstyle:MagicNumber", "checkstyle:MultipleStringLiterals" })
@AutoConfigureRestTestClient
public class IncomeExpenseControllerTests extends HateoasApiTests {

    /**
     * Verifies retrieving total income in RUB.
     */
    @Test
    public void testGetIncomeTotalRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/income/search/total?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total income in USD.
     */
    @Test
    public void testGetIncomeTotalUSD() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/income/search/total?code=USD")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total income breakdown by currency in RUB.
     */
    @Test
    public void testGetIncomeByCurrencyRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/income/search/totalByCurrency?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total income breakdown by categories in RUB.
     */
    @Test
    public void testGetIncomeByCategoriesRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/income/search/totalByCategories?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total income breakdown by organizations in RUB.
     */
    @Test
    public void testGetIncomeByOrganizationsRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/income/search/totalByOrganizations?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total expense in RUB.
     */
    @Test
    public void testGetExpenseTotalRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenses/search/total?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total expense in USD.
     */
    @Test
    public void testGetExpenseTotalUSD() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenses/search/total?code=USD")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total expense breakdown by currency in RUB.
     */
    @Test
    public void testGetExpenseByCurrencyRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenses/search/totalByCurrency?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total expense breakdown by categories in RUB.
     */
    @Test
    public void testGetExpenseByCategoriesRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenses/search/totalByCategories?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving total expense breakdown by organizations in RUB.
     */
    @Test
    public void testGetExpenseByOrganizationsRUB() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/expenses/search/totalByOrganizations?code=RUB")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

}
