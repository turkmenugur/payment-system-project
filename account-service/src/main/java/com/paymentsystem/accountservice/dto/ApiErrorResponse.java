package com.paymentsystem.accountservice.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) for providing a standardized response format for API errors.
 * This object is typically created by the application's GlobalExceptionHandler to contain
 * the details of an error that occurred during an API call.
 */
@Data
@Builder
public class ApiErrorResponse {
    private final LocalDateTime timeStamp;

    // The HTTP status code (e.g., 400 Bad Request, 404 Not Found).
    private final int status;

    // The general name of the error (e.g., "Bad Request").
    private final String error;

    private final String message;

    // The API path (URI) where the error occurred.
    private final String path;
}
