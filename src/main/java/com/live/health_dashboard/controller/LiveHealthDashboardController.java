package com.live.health_dashboard.controller;


import com.live.health_dashboard.service.HealthCheckService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LiveHealthDashboardController {

    private final HealthCheckService healthCheckService;

    public LiveHealthDashboardController(HealthCheckService healthCheckService) {
        this.healthCheckService = healthCheckService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("services", healthCheckService.getAllStatuses());
        return "dashboard";
    }
}
