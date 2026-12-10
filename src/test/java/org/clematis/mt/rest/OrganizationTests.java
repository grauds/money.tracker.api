package org.clematis.mt.rest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import static com.tngtech.keycloakmock.api.TokenConfig.aTokenConfig;


/**
 * REST API tests for Organization endpoints.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class OrganizationTests extends HateoasApiTests {

    /**
     * Verifies retrieving organizations, organization groups, and paths via the REST API with authentication.
     */
    @Test
    public void testOrganizations() {
        var auth = mock.getAccessToken(aTokenConfig().build());

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/organizationGroups/search/recursiveByParentId?id=264")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();

        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/organizations/search/recursiveOrganizationsByGroupId?id=264")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();


        getRestTestClientWithHalSupport()
            .get()
            .uri("/api/organizationGroups/search/pathById?id=303")
            .headers(h -> h.setBearerAuth(auth))
            .exchange()
            .expectStatus().isOk();
    }
}
