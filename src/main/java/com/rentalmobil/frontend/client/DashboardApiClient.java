package com.rentalmobil.frontend.client;

import com.rentalmobil.backend.dto.DashboardResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * API Client untuk ringkasan dashboard.
 */
@Component
public class DashboardApiClient {

    private final RestTemplate restTemplate;

    public DashboardApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DashboardResponse getSummary() {
        try {
            return restTemplate.getForObject("/api/dashboard/summary", DashboardResponse.class);
        } catch (RestClientException ex) {
            throw new ApiClientException(ApiErrorParser.extractMessage(ex, "Gagal mengambil ringkasan dashboard."));
        }
    }
}
