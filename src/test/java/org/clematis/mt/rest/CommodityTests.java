package org.clematis.mt.rest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for Commodity endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class CommodityTests extends HateoasApiTests {

    /**
     * Verifies retrieving commodities, commodity groups, and paths via the REST API with authentication.
     */
    @Test
    public void testCommodities() {
        var auth = mock.getAccessToken(aTokenConfig().build());

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodityGroups/search/recursiveByParentId?id=303")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodities/search/recursiveCommoditiesByGroupId?id=303")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodityGroups/search/pathById?id=303")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();
    }
}
