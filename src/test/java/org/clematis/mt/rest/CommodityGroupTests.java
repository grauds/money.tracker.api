package org.clematis.mt.rest;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;
/**
 * REST API tests for CommodityGroup endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class CommodityGroupTests extends HateoasApiTests {

    /**
     * Verifies retrieving commodity groups with recursive commodities by parent ID.
     * Note: This test expects a 500 error due to a known Spring Data REST issue.
     */
    @Test
    public void testCommodityGroups() {
        Map<String, String> uriParam = new HashMap<>();
        uriParam.put("page", "0");
        uriParam.put("size", "12");
        uriParam.put("sort", "name,DESC");
        uriParam.put("id", "303");

        // todo: implement, see https://github.com/spring-projects/spring-data-rest/issues/1213
        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/commodityGroups/search/recursiveWithCommoditiesByParentId"
                + "?page={page}&size={size}&sort={sort}&id={id}", uriParam)
            .headers(h -> h.setBearerAuth(mock.getAccessToken(aTokenConfig().build())))
            .exchange()
            .expectStatus().isNotFound();
    }
}
