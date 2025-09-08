package com.userservice.model;

/**
 * This enum defines the possible roles (USER, ADMIN) that a user can have.
 * It is used for authorization within Spring Security and ensures data consistency.
 */
public enum Role {
    USER,
    ADMIN
}
