package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.VillageRequest;
import com.agro.agroplatform.dto.response.VillageResponse;
import com.agro.agroplatform.entity.Territory;
import com.agro.agroplatform.entity.Village;
import com.agro.agroplatform.exception.DuplicateResourceException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.TerritoryRepository;
import com.agro.agroplatform.repository.VillageRepository;
import com.agro.agroplatform.service.VillageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VillageServiceImpl implements VillageService {

    private final VillageRepository villageRepository;
    private final TerritoryRepository territoryRepository;

    @Override
    public List<VillageResponse> getAllVillages() {
        return villageRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<VillageResponse> getVillagesByTerritory(Long territoryId) {
        if (!territoryRepository.existsById(territoryId)) {
            throw new ResourceNotFoundException("Territory not found.");
        }

        return villageRepository.findByTerritoryIdOrderByCreatedAtDesc(territoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public VillageResponse getVillageById(Long id) {
        return mapToResponse(getVillageOrThrow(id));
    }

    @Override
    public VillageResponse createVillage(VillageRequest request) {
        Territory territory = getTerritoryOrThrow(request.getTerritoryId());

        if (villageRepository.existsByNameAndTerritoryId(request.getName(), request.getTerritoryId())) {
            throw new DuplicateResourceException("Village already exists in this territory.");
        }

        Village village = Village.builder()
                .name(request.getName())
                .mainCrop(request.getMainCrop())
                .pincode(request.getPincode())
                .territory(territory)
                .active(true)
                .build();

        return mapToResponse(villageRepository.save(village));
    }

    @Override
    public VillageResponse updateVillage(Long id, VillageRequest request) {
        Village village = getVillageOrThrow(id);
        Territory territory = getTerritoryOrThrow(request.getTerritoryId());

        boolean movingOrRenaming = !village.getTerritory().getId().equals(request.getTerritoryId())
                || !village.getName().equalsIgnoreCase(request.getName());

        if (movingOrRenaming
                && villageRepository.existsByNameAndTerritoryId(request.getName(), request.getTerritoryId())) {
            throw new DuplicateResourceException("Village already exists in this territory.");
        }

        village.setName(request.getName());
        village.setMainCrop(request.getMainCrop());
        village.setPincode(request.getPincode());
        village.setTerritory(territory);

        return mapToResponse(villageRepository.save(village));
    }

    @Override
    public void deleteVillage(Long id) {
        Village village = getVillageOrThrow(id);
        villageRepository.delete(village);
    }

    @Override
    public List<VillageResponse> getMyVillages(String email) {
        return villageRepository.findByTerritoryAssignedOfficersEmailOrderByCreatedAtDesc(email)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Territory getTerritoryOrThrow(Long id) {
        return territoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Territory not found."));
    }

    private Village getVillageOrThrow(Long id) {
        return villageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Village not found."));
    }

    private VillageResponse mapToResponse(Village village) {
        return VillageResponse.builder()
                .id(village.getId())
                .name(village.getName())
                .mainCrop(village.getMainCrop())
                .pincode(village.getPincode())
                .active(village.isActive())
                .territoryId(village.getTerritory().getId())
                .territoryName(village.getTerritory().getName())
                .createdAt(village.getCreatedAt())
                .updatedAt(village.getUpdatedAt())
                .build();
    }
}
