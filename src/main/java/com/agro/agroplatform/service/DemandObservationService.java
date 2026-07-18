package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.DemandObservationRequest;
import com.agro.agroplatform.dto.response.DemandObservationResponse;

import java.util.List;

public interface DemandObservationService {

    List<DemandObservationResponse> getAllDemandObservations();

    DemandObservationResponse getDemandObservationById(Long id);

    List<DemandObservationResponse> getMyDemandObservations(String officerEmail);

    DemandObservationResponse getMyDemandObservationById(Long id, String officerEmail);

    DemandObservationResponse createDemandObservation(DemandObservationRequest request, String officerEmail);

    DemandObservationResponse updateDemandObservation(Long id, DemandObservationRequest request, String officerEmail);

    void deleteDemandObservation(Long id, String officerEmail);
}
