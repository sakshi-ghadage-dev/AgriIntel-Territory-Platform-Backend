package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.VisitRequest;
import com.agro.agroplatform.dto.response.VisitResponse;

import java.time.LocalDate;
import java.util.List;

public interface VisitService {

    List<VisitResponse> getAllVisits();

    VisitResponse getVisitById(Long id);

    List<VisitResponse> getMyVisits(String officerEmail);

    List<VisitResponse> getMyVisitsByDate(String officerEmail, LocalDate visitDate);

    VisitResponse getMyVisitById(Long id, String officerEmail);

    VisitResponse createVisit(VisitRequest request, String officerEmail);

    VisitResponse updateVisit(Long id, VisitRequest request, String officerEmail);

    void deleteVisit(Long id, String officerEmail);
}
