package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.PengembalianRequest;
import com.rentalmobil.backend.dto.PengembalianResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * API Client transaksi Pengembalian (RestTemplate GET, POST, PUT, DELETE).
 */
@Component
public class PengembalianApiClient {

    private final RestTemplate restTemplate;

    public PengembalianApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<PengembalianResponse> findAll() {
        try {
            PengembalianResponse[] result = restTemplate.getForObject("/api/pengembalian", PengembalianResponse[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil data pengembalian."));
        }
    }

    public PengembalianResponse findById(Long id) {
        try {
            return restTemplate.getForObject("/api/pengembalian/{id}", PengembalianResponse.class, id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil detail pengembalian."));
        }
    }

    public PengembalianResponse create(PengembalianRequest request) {
        try {
            return restTemplate.postForObject("/api/pengembalian", request, PengembalianResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menyimpan pengembalian."));
        }
    }

    public PengembalianResponse update(Long id, PengembalianRequest request) {
        try {
            return restTemplate.exchange("/api/pengembalian/{id}", HttpMethod.PUT,
                    new HttpEntity<>(request), PengembalianResponse.class, id).getBody();
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal memperbarui pengembalian."));
        }
    }

    public void delete(Long id) {
        try {
            restTemplate.delete("/api/pengembalian/{id}", id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menghapus pengembalian."));
        }
    }
}
