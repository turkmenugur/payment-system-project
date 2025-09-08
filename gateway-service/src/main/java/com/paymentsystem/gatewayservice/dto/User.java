package com.paymentsystem.gatewayservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) representing a user's core information.
 * This class is used to transfer user data between microservices,
 * specifically from the user-service to the gateway.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String id;
    private String username;
    private Role role;
}
