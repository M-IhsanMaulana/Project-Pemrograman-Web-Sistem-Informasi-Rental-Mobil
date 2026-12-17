package com.rentalmobil.frontend.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;

import java.util.ArrayList;
import java.util.List;

/**
 * Helper untuk mengambil pesan error dari body JSON backend (ApiError)
 * agar notifikasi di frontend informatif.
 */
public final class ApiErrorParser {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ApiErrorParser() {
    }

    public static String extractMessage(RestClientException ex, String defaultMessage) {
        if (ex instanceof HttpStatusCodeException httpEx) {
            String body = httpEx.getResponseBodyAsString();
            if (body != null && !body.isBlank()) {
                try {
                    JsonNode json = MAPPER.readTree(body);
                    if (json.hasNonNull("message")) {
                        StringBuilder message = new StringBuilder(json.get("message").asText());
                        JsonNode errors = json.get("errors");
                        if (errors != null && errors.isObject() && errors.size() > 0) {
                            List<String> details = new ArrayList<>();
                            errors.fields().forEachRemaining(e -> details.add(e.getValue().asText()));
                            message.append(": ").append(String.join(", ", details));
                        }
                        return message.toString();
                    }
                } catch (Exception ignored) {
                    // Body bukan JSON -> pakai pesan default di bawah.
                }
            }
            return "Terjadi kesalahan pada server (HTTP " + httpEx.getStatusCode().value() + ")";
        }
        return defaultMessage + " Pastikan server berjalan dan koneksi database tersedia.";
    }
}
