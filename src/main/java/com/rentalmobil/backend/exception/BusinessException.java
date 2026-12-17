package com.rentalmobil.backend.exception;

/**
 * Dilempar ketika request valid secara format, tetapi melanggar aturan bisnis.
 * Contoh: menyewa mobil yang statusnya sedang DISEWA.
 * GlobalExceptionHandler mengubahnya menjadi HTTP 409 (Conflict).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
