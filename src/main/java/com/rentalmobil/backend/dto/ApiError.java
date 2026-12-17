package com.rentalmobil.backend.dto;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Format standar body error untuk semua REST API.
 * Contoh:
 * {
 *   "timestamp": "2026-12-17T10:00:00",
 *   "status": 404,
 *   "error": "Not Found",
 *   "message": "Mobil dengan id 99 tidak ditemukan",
 *   "path": "/api/mobil/99",
 *   "errors": null
 * }
 */
public class ApiError {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> errors;

    public ApiError() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiError(int status, String error, String message, String path, Map<String, String> errors) {
        this();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.errors = errors;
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

    public Map<String, String> getErrors() {
        return errors;
    }
}
