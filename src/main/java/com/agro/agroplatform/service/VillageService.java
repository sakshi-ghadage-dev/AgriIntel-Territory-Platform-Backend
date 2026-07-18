package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.VillageRequest;
import com.agro.agroplatform.dto.response.VillageResponse;

import java.util.List;

public interface VillageService {

    List<VillageResponse> getAllVillages();

    List<VillageResponse> getVillagesByTerritory(Long territoryId);

    VillageResponse getVillageById(Long id);

    VillageResponse createVillage(VillageRequest request);

    VillageResponse updateVillage(Long id, VillageRequest request);

    void deleteVillage(Long id);

    List<VillageResponse> getMyVillages(String email);
}
