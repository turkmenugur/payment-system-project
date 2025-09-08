package com.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This DTO (Data Transfer Object) is used to capture the user's login credentials
 * (username and password) from incoming API requests.
 * It provides a structured way to handle and validate the login data.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    private String username;
    private String password;
}
