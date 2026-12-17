package com.rentalmobil.frontend.web;

import com.rentalmobil.backend.dto.DashboardResponse;
import com.rentalmobil.backend.dto.PenyewaanResponse;
import com.rentalmobil.frontend.client.ApiClientException;
import com.rentalmobil.frontend.client.DashboardApiClient;
import com.rentalmobil.frontend.client.PenyewaanApiClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Controller halaman Dashboard.
 * Alur: Thymeleaf -> DashboardWebController -> RestTemplate -> REST API backend.
 */
@Controller
public class DashboardWebController {

    private final DashboardApiClient dashboardApiClient;
    private final PenyewaanApiClient penyewaanApiClient;

    public DashboardWebController(DashboardApiClient dashboardApiClient,
                                  PenyewaanApiClient penyewaanApiClient) {
        this.dashboardApiClient = dashboardApiClient;
        this.penyewaanApiClient = penyewaanApiClient;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        try {
            model.addAttribute("summary", dashboardApiClient.getSummary());
            List<PenyewaanResponse> penyewaan = penyewaanApiClient.findAll();
            model.addAttribute("penyewaanTerbaru", penyewaan.stream().limit(5).toList());
        } catch (ApiClientException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("summary", new DashboardResponse());
            model.addAttribute("penyewaanTerbaru", List.of());
        }
        return "dashboard";
    }
}
