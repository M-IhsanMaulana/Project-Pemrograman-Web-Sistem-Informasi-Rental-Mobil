package com.rentalmobil.frontend.client;

/**
 * Exception yang dilempar API client frontend ketika backend mengembalikan
 * error (4xx / 5xx) atau tidak bisa dihubungi. Pesannya siap ditampilkan
 * sebagai notifikasi di halaman Thymeleaf.
 */
public class ApiClientException extends RuntimeException {

    public ApiClientException(String message) {
        super(message);
    }
}
