package com.userservice.controller;

import com.userservice.model.User;
import com.userservice.dto.LoginRequest;
import com.userservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This REST controller serves as the primary entry point for user authentication-related API requests.
 * It handles public endpoints for user registration (/register) and an internal endpoint for validation (/auth/validate).
 * It orchestrates the user creation process and manages the authentication flow.
 */
@RestController
@RequestMapping("/")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user){
        User registeredUser = userService.registerUser(user);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/auth/validate")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        User user = userService.validateUser(loginRequest);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}