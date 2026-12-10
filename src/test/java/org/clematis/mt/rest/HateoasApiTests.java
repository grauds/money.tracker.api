package org.clematis.mt.rest;

import org.clematis.mt.ClematisMoneyTrackerApplicationTests;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.test.web.servlet.client.RestTestClient;

import static com.tngtech.keycloakmock.api.ServerConfig.aServerConfig;
import com.tngtech.keycloakmock.junit5.KeycloakMockExtension;

/**
 * Abstract base class for HATEOAS REST API tests.
 * Provides a shared Keycloak mock and configured RestTestClient with HAL message converter support.
 */
@AutoConfigureRestTestClient
abstract class HateoasApiTests extends ClematisMoneyTrackerApplicationTests {

    @RegisterExtension
    static KeycloakMockExtension mock = new KeycloakMockExtension(
        aServerConfig().withDefaultRealm("clematis").build()
    );

    @Autowired
    protected RestTestClient restTestClient;

    @Autowired
    @Qualifier("halJacksonHttpMessageConverter")
    private HttpMessageConverter<?> halJacksonHttpMessageConverter;

    /**
     * Returns a RestTestClient configured with the HAL message converter and HAL Accept header
     * for Spring Data REST / HATEOAS endpoints (PagedModel, EntityModel, CollectionModel).
     *
     * @return RestTestClient with HAL support
     */
    protected RestTestClient getRestTestClientWithHalSupport() {
        return restTestClient.mutate()
            .configureMessageConverters(converters -> converters.addCustomConverter(halJacksonHttpMessageConverter))
            .defaultHeader(HttpHeaders.ACCEPT, MediaTypes.HAL_JSON_VALUE)
            .build();
    }
}
