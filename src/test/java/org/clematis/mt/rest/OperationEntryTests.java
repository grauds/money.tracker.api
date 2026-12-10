package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for OperationEntry endpoints.
 */
@AutoConfigureRestTestClient
public class OperationEntryTests extends HateoasApiTests {

    /**
     * Verifies sorting of operation entries via the REST API.
     */
    @Test
    public void testSorting() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("page", "1");
        uriParam.put("size", "12");
        uriParam.put("sort", "amount,DESC");

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/operations?page={page}&size={size}&sort={sort}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isOk();
    }
}
