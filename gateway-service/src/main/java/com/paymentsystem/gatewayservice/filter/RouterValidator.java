package com.paymentsystem.gatewayservice.filter;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.function.Predicate;

/**
 * A utility class to determine which API endpoints are public and which require authentication.
 * It's used by the AuthenticationFilter to decide whether to validate a JWT.
 */
@Component
public class RouterValidator {

    /**
     * A list of public API endpoints that do not require authentication.
     */
    public static final List<String> openApiEndpoints = List.of(
            "/api/auth/register",
            "/api/auth/login"
    );

    /**
     * A Predicate that tests if a given ServerHttpRequest is a "secured" endpoint.
     * It returns true if the request URI path is NOT in the openApiEndpoints list.
     */
    public Predicate<ServerHttpRequest> isSecured =
            request -> openApiEndpoints
                    .stream()
                    .noneMatch(uri -> request.getURI().getPath().contains(uri));

}
