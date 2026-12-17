package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.KaryawanRequest;
import com.rentalmobil.backend.dto.KaryawanResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * API Client master data Karyawan (RestTemplate GET, POST, PUT, DELETE).
 */
@Component
public class KaryawanApiClient {

    private final RestTemplate restTemplate;

    public KaryawanApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<KaryawanResponse> findAll() {
        try {
            KaryawanResponse[] result = restTemplate.getForObject("/api/karyawan", KaryawanResponse[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil data karyawan."));
        }
    }

    public KaryawanResponse findById(Long id) {
        try {
            return restTemplate.getForObject("/api/karyawan/{id}", KaryawanResponse.class, id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil detail karyawan."));
        }
    }

    public KaryawanResponse create(KaryawanRequest request) {
        try {
            return restTemplate.postForObject("/api/karyawan", request, KaryawanResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menambahkan karyawan."));
        }
    }

    public KaryawanResponse update(Long id, KaryawanRequest request) {
        try {
            return restTemplate.exchange("/api/karyawan/{id}", HttpMethod.PUT,
                    new HttpEntity<>(request), KaryawanResponse.class, id).getBody();
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal memperbarui data karyawan."));
        }
    }

    public void delete(Long id) {
        try {
            restTemplate.delete("/api/karyawan/{id}", id);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal menghapus karyawan."));
        }
    }
}
