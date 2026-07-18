package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.response.AnalyticsResponse;
import com.agro.agroplatform.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/api/admin/analytics/dashboard")
    public ResponseEntity<AnalyticsResponse> getAdminDashboard() {
        return ResponseEntity.ok(analyticsService.getAdminDashboard());
    }

    @GetMapping("/api/officer/analytics/dashboard")
    public ResponseEntity<AnalyticsResponse> getOfficerDashboard(Authentication authentication) {
        return ResponseEntity.ok(analyticsService.getOfficerDashboard(authentication.getName()));
    }
}
