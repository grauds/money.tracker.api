package org.clematis.mt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;

/**
 * Security configuration for local development (no authentication).
 */
@Configuration
@EnableWebSecurity
@Conditional(LocalEnvironment.class)
public class NoSecurityConfig {

    public static final String ALL_REGEXP = "/**";

    private final CorsConfigurationSource corsConfigurationSource;

    public NoSecurityConfig(CorsConfigurationSource corsConfigurationSource) {
        this.corsConfigurationSource = corsConfigurationSource;
    }

    /**
     * Creates the security filter chain permitting all requests.
     * @param http http security
     * @return security filter chain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers(ALL_REGEXP).permitAll());

        return http.build();

    }
}