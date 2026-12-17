package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.PelangganRequest;
import com.rentalmobil.backend.dto.PelangganResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * API Client master data Pelanggan (RestTemplate GET, POST, PUT, DELETE).
 */
@Component
public class PelangganApiClient {

    private final RestTemplate restTemplate;

    public PelangganApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<PelangganResponse> findAll() {
        try {
            PelangganResponse[] result = restTemplate.getForObject("/api/pelanggan", PelangganResponse[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil data pelanggan."));
        }
    }

    public PelangganResponse findById(Long id) {
        try {
            return restTemplate.getForObject("/api/pelanggan/{id}", PelangganResponse.class, id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil detail pelanggan."));
        }
    }

    public PelangganResponse create(PelangganRequest request) {
        try {
            return restTemplate.postForObject("/api/pelanggan", request, PelangganResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menambahkan pelanggan."));
        }
    }

    public PelangganResponse update(Long id, PelangganRequest request) {
        try {
            return restTemplate.exchange("/api/pelanggan/{id}", HttpMethod.PUT,
                    new HttpEntity<>(request), PelangganResponse.class, id).getBody();
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal memperbarui data pelanggan."));
        }
    }

    public void delete(Long id) {
        try {
            restTemplate.delete("/api/pelanggan/{id}", id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menghapus pelanggan."));
        }
    }
}
