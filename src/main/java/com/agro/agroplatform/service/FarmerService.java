package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.FarmerRequest;
import com.agro.agroplatform.dto.response.FarmerResponse;

import java.util.List;

public interface FarmerService {

    List<FarmerResponse> getAllFarmers();

    FarmerResponse getFarmerById(Long id);

    List<FarmerResponse> getMyFarmers(String officerEmail);

    FarmerResponse getMyFarmerById(Long id, String officerEmail);

    FarmerResponse createFarmer(FarmerRequest request, String officerEmail);

    FarmerResponse updateFarmer(Long id, FarmerRequest request, String officerEmail);

    void deleteFarmer(Long id, String officerEmail);
}
