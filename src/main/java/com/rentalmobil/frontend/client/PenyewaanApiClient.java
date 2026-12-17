package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.PenyewaanRequest;
import com.rentalmobil.backend.dto.PenyewaanResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * API Client transaksi Penyewaan (RestTemplate GET, POST, PUT, DELETE).
 */
@Component
public class PenyewaanApiClient {

    private final RestTemplate restTemplate;

    public PenyewaanApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<PenyewaanResponse> findAll() {
        try {
            PenyewaanResponse[] result = restTemplate.getForObject("/api/penyewaan", PenyewaanResponse[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil data penyewaan."));
        }
    }

    public PenyewaanResponse findById(Long id) {
        try {
            return restTemplate.getForObject("/api/penyewaan/{id}", PenyewaanResponse.class, id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil detail penyewaan."));
        }
    }

    public PenyewaanResponse create(PenyewaanRequest request) {
        try {
            return restTemplate.postForObject("/api/penyewaan", request, PenyewaanResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menyimpan penyewaan."));
        }
    }

    public PenyewaanResponse update(Long id, PenyewaanRequest request) {
        try {
            return restTemplate.exchange("/api/penyewaan/{id}", HttpMethod.PUT,
                    new HttpEntity<>(request), PenyewaanResponse.class, id).getBody();
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal memperbarui penyewaan."));
        }
    }

    public void delete(Long id) {
        try {
            restTemplate.delete("/api/penyewaan/{id}", id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menghapus penyewaan."));
        }
    }
}
