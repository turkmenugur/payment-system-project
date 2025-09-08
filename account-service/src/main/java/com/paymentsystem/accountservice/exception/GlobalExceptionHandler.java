package com.paymentsystem.accountservice.exception;

import com.paymentsystem.accountservice.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

/**
 * This class serves as a central exception handler for all REST controllers in the application.
 * Each @ExceptionHandler method catches a specific type of error and returns a standardized API error response.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles business logic exceptions such as IllegalStateException and IllegalArgumentException.
     * These errors typically occur due to an invalid request (e.g., insufficient balance, negative amount).
     * This method returns a 400 Bad Request HTTP status code with a descriptive error message to the client.
     *
     * @param ex The exception object being handled.
     * @param request The request details object.
     * @return A ResponseEntity with a 400 Bad Request status and an ApiErrorResponse.
     */
    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiErrorResponse> handleBadRequestException(Exception ex, ServletWebRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequest().getRequestURI())
                .build();
        return new ResponseEntity<>(apiErrorResponse, status);
    }

    /**
     * Handles exceptions where a requested resource cannot be found, such as NoSuchElementException.
     * This can be thrown when a record is not found in the database for a given ID.
     * It returns a 404 Not Found HTTP status code to the client.
     *
     * @param ex The exception object being handled.
     * @param request The request details object.
     * @return A ResponseEntity with a 404 Not Found status and an ApiErrorResponse.
     */
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFoundException(NoSuchElementException ex, ServletWebRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .timeStamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequest().getRequestURI())
                .build();
        return new ResponseEntity<>(apiErrorResponse, status);
    }
}
