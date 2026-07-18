package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.OfficerRequest;
import com.agro.agroplatform.dto.request.OfficerUpdateRequest;
import com.agro.agroplatform.dto.request.ResetPasswordRequest;
import com.agro.agroplatform.dto.response.OfficerResponse;

import java.util.List;

public interface FieldOfficerService {

    List<OfficerResponse> getAllOfficers();

    OfficerResponse createOfficer(OfficerRequest request);

    OfficerResponse updateOfficer(Long id, OfficerUpdateRequest request);

    OfficerResponse deactivateOfficer(Long id);

    OfficerResponse activateOfficer(Long id);

    OfficerResponse resetPassword(Long id, ResetPasswordRequest request);
}
