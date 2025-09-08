package com.paymentsystem.gatewayservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * This class configures the WebClient object, which is used to send HTTP requests to other microservices.
 * This configuration is critical for inter-service communication in a reactive architecture.
 */
@Configuration
public class WebClientConfig {

    /**
     * Defines a WebClient.Builder object as a Spring Bean using the @LoadBalanced annotation.
     * This annotation enables the WebClient to discover services via Eureka and perform
     * client-side load balancing when multiple instances of a service are running.
     *
     * @return A configured WebClient.Builder object.
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancedWebClientBuilder() {
        return WebClient.builder();
    }

}
