package com.rentalmobil.backend.exception;

/**
 * Dilempar ketika data yang diminta tidak ada di database.
 * GlobalExceptionHandler mengubahnya menjadi HTTP 404.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
