package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.response.AnalyticsResponse;
import com.agro.agroplatform.enums.Role;
import com.agro.agroplatform.repository.CompetitorObservationRepository;
import com.agro.agroplatform.repository.DealerRepository;
import com.agro.agroplatform.repository.DemandObservationRepository;
import com.agro.agroplatform.repository.FarmerRepository;
import com.agro.agroplatform.repository.FeedbackRepository;
import com.agro.agroplatform.repository.FollowUpRepository;
import com.agro.agroplatform.repository.TerritoryRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.repository.VillageRepository;
import com.agro.agroplatform.repository.VisitRepository;
import com.agro.agroplatform.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private static final String PENDING = "PENDING";
    private static final String COMPLETED = "COMPLETED";

    private final UserRepository userRepository;
    private final TerritoryRepository territoryRepository;
    private final VillageRepository villageRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final VisitRepository visitRepository;
    private final FollowUpRepository followUpRepository;
    private final FeedbackRepository feedbackRepository;
    private final DemandObservationRepository demandObservationRepository;
    private final CompetitorObservationRepository competitorObservationRepository;

    @Override
    public AnalyticsResponse getAdminDashboard() {
        return AnalyticsResponse.builder()
                .totalOfficers(userRepository.countByRole(Role.FIELD_OFFICER))
                .activeOfficers(userRepository.countByRoleAndActive(Role.FIELD_OFFICER, true))
                .inactiveOfficers(userRepository.countByRoleAndActive(Role.FIELD_OFFICER, false))
                .totalTerritories(territoryRepository.count())
                .totalVillages(villageRepository.count())
                .totalFarmers(farmerRepository.count())
                .totalDealers(dealerRepository.count())
                .totalVisits(visitRepository.count())
                .pendingFollowUps(followUpRepository.countByStatus(PENDING))
                .completedFollowUps(followUpRepository.countByStatus(COMPLETED))
                .totalFeedback(feedbackRepository.count())
                .totalDemandObservations(demandObservationRepository.count())
                .totalCompetitorObservations(competitorObservationRepository.count())
                .build();
    }

    @Override
    public AnalyticsResponse getOfficerDashboard(String officerEmail) {
        return AnalyticsResponse.builder()
                .totalTerritories(territoryRepository.countByAssignedOfficersEmail(officerEmail))
                .totalVillages(villageRepository.countByTerritoryAssignedOfficersEmail(officerEmail))
                .totalFarmers(farmerRepository.countByCreatedByEmail(officerEmail))
                .totalDealers(dealerRepository.countByCreatedByEmail(officerEmail))
                .totalVisits(visitRepository.countByVisitedByEmail(officerEmail))
                .todayVisits(visitRepository.countByVisitedByEmailAndVisitDate(officerEmail, LocalDate.now()))
                .pendingFollowUps(followUpRepository.countByAssignedToEmailAndStatus(officerEmail, PENDING))
                .completedFollowUps(followUpRepository.countByAssignedToEmailAndStatus(officerEmail, COMPLETED))
                .overdueFollowUps(followUpRepository.countByAssignedToEmailAndDueDateBeforeAndStatusNot(
                        officerEmail,
                        LocalDate.now(),
                        COMPLETED
                ))
                .totalFeedback(feedbackRepository.countByRecordedByEmail(officerEmail))
                .totalDemandObservations(demandObservationRepository.countByRecordedByEmail(officerEmail))
                .totalCompetitorObservations(competitorObservationRepository.countByRecordedByEmail(officerEmail))
                .build();
    }
}
