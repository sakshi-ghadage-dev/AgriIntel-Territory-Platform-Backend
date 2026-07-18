package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.FollowUpRequest;
import com.agro.agroplatform.dto.request.FollowUpStatusRequest;
import com.agro.agroplatform.dto.response.FollowUpResponse;

import java.util.List;

public interface FollowUpService {

    List<FollowUpResponse> getAllFollowUps();

    FollowUpResponse getFollowUpById(Long id);

    List<FollowUpResponse> getMyFollowUps(String officerEmail, String status, boolean overdue);

    FollowUpResponse getMyFollowUpById(Long id, String officerEmail);

    FollowUpResponse createFollowUp(FollowUpRequest request, String officerEmail);

    FollowUpResponse updateFollowUp(Long id, FollowUpRequest request, String officerEmail);

    FollowUpResponse updateStatus(Long id, FollowUpStatusRequest request, String officerEmail);

    void deleteFollowUp(Long id, String officerEmail);
}
