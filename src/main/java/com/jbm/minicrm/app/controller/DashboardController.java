package com.jbm.minicrm.app.controller;

import org.springframework.web.bind.annotation.*;

import com.jbm.minicrm.app.dto.DashboardResponseDTO;
import com.jbm.minicrm.app.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public DashboardResponseDTO getStats() {
        return dashboardService.getDashboardStats();
    }
}