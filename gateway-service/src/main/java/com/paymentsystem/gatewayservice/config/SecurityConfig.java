package com.paymentsystem.gatewayservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

/**
 * This class configures the reactive security filter chain for the API Gateway.
 * It defines how security rules will be applied in the WebFlux-based architecture.
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    /**
     * Defines the security filter chain as a Spring Bean.
     * It allows all requests to pass through without authentication by default.
     * The actual JWT validation will be handled by a later filter (AuthenticationFilter).
     *
     * @param http The ServerHttpSecurity object used to configure security rules.
     * @return A configured SecurityWebFilterChain object.
     */
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                // Disables CSRF protection, which is a good practice for stateless, JWT-based applications.
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                // The main authentication will be managed by custom filters.
                .authorizeExchange(exchange -> exchange.anyExchange().permitAll())
                .build();
    }
}
