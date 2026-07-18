package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.response.AnalyticsResponse;

public interface AnalyticsService {

    AnalyticsResponse getAdminDashboard();

    AnalyticsResponse getOfficerDashboard(String officerEmail);
}
