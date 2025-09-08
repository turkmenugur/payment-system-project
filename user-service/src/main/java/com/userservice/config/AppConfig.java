package com.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * This class provides bean definitions for the application's core components.
 * By using the @Configuration annotation, Spring automatically discovers and
 * processes the beans defined within this class.
 */
@Configuration
public class AppConfig {
    /**
     * Defines a BCryptPasswordEncoder bean to be used for password hashing.
     * BCrypt is a strong, widely-used hashing algorithm, crucial for securely
     * storing user passwords in the database.
     *
     * @return A configured BCryptPasswordEncoder instance.
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
