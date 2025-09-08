package com.paymentsystem.gatewayservice.controller;

import com.paymentsystem.gatewayservice.dto.AuthResponse;
import com.paymentsystem.gatewayservice.dto.LoginRequest;
import com.paymentsystem.gatewayservice.dto.User;
import com.paymentsystem.gatewayservice.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * This class manages API endpoints related to authentication.
 * Its main task is to forward user login requests to the "user-service" microservice
 * and, after successful validation, generate and return a JWT (JSON Web Token).
 * In a microservice architecture, this acts as a central gateway for security
 * and access control, consolidating the responsibility of authentication into a single point
 * instead of requiring each microservice to implement its own logic.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final WebClient.Builder webClientBuilder;
    private final JwtUtil jwtUtil;

    public AuthController(WebClient.Builder webClientBuilder, JwtUtil jwtUtil) {
        this.webClientBuilder = webClientBuilder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<AuthResponse>> login(@RequestBody LoginRequest loginRequest) {
        return webClientBuilder.build().post()
                .uri("http://user-service/auth/validate")
                .body(Mono.just(loginRequest), LoginRequest.class)
                .retrieve()
                .bodyToMono(User.class)
                .map(user -> {
                    String token = jwtUtil.generateToken(user);
                    return ResponseEntity.ok(new AuthResponse(token));
                })
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()));
    }
}
