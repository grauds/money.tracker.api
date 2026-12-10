package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for InOutDelta endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class InOutDeltaTests extends HateoasApiTests {

    /**
     * Verifies retrieving in/out deltas via the REST API with authentication.
     */
    @SuppressWarnings("checkstyle:MultipleStringLiterals")
    @Test
    public void testInOutDeltas() {
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/inOutDeltas")
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }

    /**
     * Verifies retrieving in/out deltas filtered by currency code.
     */
    @Test
    public void testDeltasInCode() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("code", "USD");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/inOutDeltas/search/code?code={code}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }
}
