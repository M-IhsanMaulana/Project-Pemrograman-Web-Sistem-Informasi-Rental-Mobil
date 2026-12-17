package com.rentalmobil.backend.controller;

import com.rentalmobil.backend.dto.DashboardResponse;
import com.rentalmobil.backend.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API ringkasan dashboard.
 * GET /api/dashboard/summary
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardRestController {

    private final DashboardService dashboardService;

    public DashboardRestController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardResponse summary() {
        return dashboardService.getRingkasan();
    }
}
