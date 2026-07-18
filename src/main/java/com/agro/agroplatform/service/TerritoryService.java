package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.TerritoryRequest;
import com.agro.agroplatform.dto.response.TerritoryResponse;

import java.util.List;

public interface TerritoryService {

    List<TerritoryResponse> getAllTerritories();

    TerritoryResponse getTerritoryById(Long id);

    TerritoryResponse createTerritory(TerritoryRequest request);

    TerritoryResponse updateTerritory(Long id, TerritoryRequest request);

    void deleteTerritory(Long id);

    TerritoryResponse assignOfficer(Long territoryId, Long officerId);

    TerritoryResponse removeOfficer(Long territoryId, Long officerId);

    List<TerritoryResponse> getTerritoriesByOfficer(Long officerId);

    List<TerritoryResponse> getMyTerritories(String email);
}
