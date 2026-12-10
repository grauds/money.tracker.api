package org.clematis.mt.rest;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.hateoas.PagedModel;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * REST API tests for LastExpenseItem endpoints.
 */
@AutoConfigureRestTestClient
public class LastExpenseItemTests extends HateoasApiTests {

    /**
     * Verifies retrieving last expense items via the REST API with authentication.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testLastExpenseItems() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/lastExpenseItems/search")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();

    }

    /**
     * Verifies searching last expense items by name prefix via the REST API.
     */
    @SuppressWarnings("checkstyle:MagicNumber")
    @Test
    @SuppressFBWarnings
    public void testSearchLastExpenseItems() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("name", "Н");
        uriParam.put("page", "1");
        uriParam.put("size", "12");
        uriParam.put("sort", "name,DESC");

        var result = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/lastExpenseItems/search/findByNameStarting"
                + "?name={name}&page={page}&size={size}&sort={sort}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(PagedModel.class)
            .returnResult()
            .getResponseBody();

        Assertions.assertEquals(16, Objects.requireNonNull(
                Objects.requireNonNull(result).getMetadata()
        ).getTotalElements());
    }
}
