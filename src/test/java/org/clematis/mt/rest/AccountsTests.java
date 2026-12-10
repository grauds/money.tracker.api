package org.clematis.mt.rest;

import java.util.Collection;

import org.clematis.mt.model.AccountTotal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.hateoas.PagedModel;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * REST API tests for Accounts endpoints.
 */
@SuppressWarnings("checkstyle:MagicNumber")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class AccountsTests extends HateoasApiTests {


    /**
     * Verifies retrieving accounts via the REST API with authentication.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testAccounts() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accounts")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving account groups via the REST API with authentication.
     */
    @Test
    public void testAccountGroups() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountGroups")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies retrieving account totals via the REST API with authentication.
     */
    @Test
    @SuppressFBWarnings
    public void getBalances() {
        var result = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/accountsTotals")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(PagedModel.class)
            .returnResult();

        Assertions.assertNotNull(result);
        PagedModel<AccountTotal> body = result.getResponseBody();
        Assertions.assertNotNull(body);

        Collection<AccountTotal> totals = body.getContent();
        Assertions.assertNotNull(totals);
        Assertions.assertEquals(17, totals.size());
    }
}
