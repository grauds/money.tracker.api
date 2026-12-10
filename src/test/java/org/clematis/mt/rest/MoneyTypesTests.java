package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.clematis.mt.model.MoneyType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.hateoas.PagedModel;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;

/**
 * REST API tests for MoneyType endpoints.
 */
@AutoConfigureRestTestClient
public class MoneyTypesTests extends HateoasApiTests {

    /**
     * Verifies retrieving all money types via the REST API with authentication.
     */
    @SuppressWarnings({ "checkstyle:MultipleStringLiterals", "checkstyle:MagicNumber" })
    @Test
    public void testMoneyTypes() {
        var result = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/moneyTypes")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(PagedModel.class)
            .returnResult()
            .getResponseBody();

        Assertions.assertEquals(5, Objects.requireNonNull(result).getContent().size());
    }

    /**
     * Verifies finding a money type by its code via the REST API.
     */
    @Test
    public void testFindByCode() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("code", "USD");

        var result = getRestTestClientWithHalSupport()
            .get()
            .uri("/api/moneyTypes/search/findByCode?code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk()
            .expectBody(MoneyType.class)
            .returnResult()
            .getResponseBody();

        Assertions.assertEquals("Доллар США", Objects.requireNonNull(result).getName());
    }
}
