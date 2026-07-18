package com.agro.agroplatform.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsResponse {

    private long totalOfficers;
    private long activeOfficers;
    private long inactiveOfficers;
    private long totalTerritories;
    private long totalVillages;
    private long totalFarmers;
    private long totalDealers;
    private long totalVisits;
    private long todayVisits;
    private long pendingFollowUps;
    private long completedFollowUps;
    private long overdueFollowUps;
    private long totalFeedback;
    private long totalDemandObservations;
    private long totalCompetitorObservations;
}
