package com.rewards.exception;

/**
 * Simple Customer-not-found exception for resources.
 */
public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
