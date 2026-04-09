package com.rewards.response;

import java.time.LocalDateTime;
/**
 * Standard API error response object used to send structured error details
 * to clients in case of failures.
 *
 * <p>This class is typically returned by global exception handlers
 * (e.g., {@code @RestControllerAdvice}) to ensure consistent error responses
 * across all REST APIs.</p>
 *
 * <p>Example JSON response:</p>
 * <pre>
 * {
 *   "timestamp": "2026-04-09T13:45:00",
 *   "status": 404,
 *   "error": "Not Found",
 *   "message": "Customer not found",
 *   "path": "/api/customers/CUST-123"
 * }
 * </pre>
 */
public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    public ErrorResponse(LocalDateTime timestamp, int status, String error, String message, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }
}
