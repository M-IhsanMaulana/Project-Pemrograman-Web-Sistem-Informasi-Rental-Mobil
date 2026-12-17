package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.MobilRequest;
import com.rentalmobil.backend.dto.MobilResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * API Client master data Mobil.
 * Menggunakan RestTemplate untuk GET, POST, PUT, DELETE ke backend.
 */
@Component
public class MobilApiClient {

    private final RestTemplate restTemplate;

    public MobilApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<MobilResponse> findAll() {
        try {
            MobilResponse[] result = restTemplate.getForObject("/api/mobil", MobilResponse[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil data mobil."));
        }
    }

    public MobilResponse findById(Long id) {
        try {
            return restTemplate.getForObject("/api/mobil/{id}", MobilResponse.class, id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil detail mobil."));
        }
    }

    public MobilResponse create(MobilRequest request) {
        try {
            return restTemplate.postForObject("/api/mobil", request, MobilResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menambahkan mobil."));
        }
    }

    public MobilResponse update(Long id, MobilRequest request) {
        try {
            return restTemplate.exchange("/api/mobil/{id}", HttpMethod.PUT,
                    new HttpEntity<>(request), MobilResponse.class, id).getBody();
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal memperbarui data mobil."));
        }
    }

    public void delete(Long id) {
        try {
            restTemplate.delete("/api/mobil/{id}", id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menghapus mobil."));
        }
    }
}
