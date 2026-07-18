package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.CompetitorObservationRequest;
import com.agro.agroplatform.dto.response.CompetitorObservationResponse;

import java.util.List;

public interface CompetitorObservationService {

    List<CompetitorObservationResponse> getAllCompetitorObservations();

    CompetitorObservationResponse getCompetitorObservationById(Long id);

    List<CompetitorObservationResponse> getMyCompetitorObservations(String officerEmail);

    CompetitorObservationResponse getMyCompetitorObservationById(Long id, String officerEmail);

    CompetitorObservationResponse createCompetitorObservation(CompetitorObservationRequest request, String officerEmail);

    CompetitorObservationResponse updateCompetitorObservation(Long id, CompetitorObservationRequest request, String officerEmail);

    void deleteCompetitorObservation(Long id, String officerEmail);
}
