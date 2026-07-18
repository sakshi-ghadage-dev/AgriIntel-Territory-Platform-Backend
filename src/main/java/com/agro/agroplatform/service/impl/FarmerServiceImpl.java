package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.FarmerRequest;
import com.agro.agroplatform.dto.response.FarmerResponse;
import com.agro.agroplatform.entity.Farmer;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.entity.Village;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.DuplicateResourceException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.FarmerRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.repository.VillageRepository;
import com.agro.agroplatform.service.FarmerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FarmerServiceImpl implements FarmerService {

    private final FarmerRepository farmerRepository;
    private final VillageRepository villageRepository;
    private final UserRepository userRepository;

    @Override
    public List<FarmerResponse> getAllFarmers() {
        return farmerRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public FarmerResponse getFarmerById(Long id) {
        return mapToResponse(getFarmerOrThrow(id));
    }

    @Override
    public List<FarmerResponse> getMyFarmers(String officerEmail) {
        return farmerRepository.findByCreatedByEmailOrderByCreatedAtDesc(officerEmail)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public FarmerResponse getMyFarmerById(Long id, String officerEmail) {
        return mapToResponse(getMyFarmerOrThrow(id, officerEmail));
    }

    @Override
    public FarmerResponse createFarmer(FarmerRequest request, String officerEmail) {
        if (farmerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Farmer phone number already exists.");
        }

        Village village = getAssignedVillageOrThrow(request.getVillageId(), officerEmail);
        User officer = getOfficerOrThrow(officerEmail);

        Farmer farmer = Farmer.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .landSize(request.getLandSize())
                .mainCrop(request.getMainCrop())
                .irrigationType(request.getIrrigationType())
                .soilType(request.getSoilType())
                .farmingType(request.getFarmingType())
                .notes(request.getNotes())
                .village(village)
                .createdBy(officer)
                .active(true)
                .build();

        return mapToResponse(farmerRepository.save(farmer));
    }

    @Override
    public FarmerResponse updateFarmer(Long id, FarmerRequest request, String officerEmail) {
        Farmer farmer = getMyFarmerOrThrow(id, officerEmail);

        if (!farmer.getPhone().equals(request.getPhone()) && farmerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Farmer phone number already exists.");
        }

        Village village = getAssignedVillageOrThrow(request.getVillageId(), officerEmail);

        farmer.setName(request.getName());
        farmer.setPhone(request.getPhone());
        farmer.setLandSize(request.getLandSize());
        farmer.setMainCrop(request.getMainCrop());
        farmer.setIrrigationType(request.getIrrigationType());
        farmer.setSoilType(request.getSoilType());
        farmer.setFarmingType(request.getFarmingType());
        farmer.setNotes(request.getNotes());
        farmer.setVillage(village);

        return mapToResponse(farmerRepository.save(farmer));
    }

    @Override
    public void deleteFarmer(Long id, String officerEmail) {
        Farmer farmer = getMyFarmerOrThrow(id, officerEmail);
        farmerRepository.delete(farmer);
    }

    private Farmer getFarmerOrThrow(Long id) {
        return farmerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));
    }

    private Farmer getMyFarmerOrThrow(Long id, String officerEmail) {
        return farmerRepository.findByIdAndCreatedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));
    }

    private Village getAssignedVillageOrThrow(Long villageId, String officerEmail) {
        if (!villageRepository.existsByIdAndTerritoryAssignedOfficersEmail(villageId, officerEmail)) {
            throw new BadRequestException("Village is not assigned to this field officer.");
        }

        return villageRepository.findById(villageId)
                .orElseThrow(() -> new ResourceNotFoundException("Village not found."));
    }

    private User getOfficerOrThrow(String officerEmail) {
        return userRepository.findByEmail(officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private FarmerResponse mapToResponse(Farmer farmer) {
        return FarmerResponse.builder()
                .id(farmer.getId())
                .name(farmer.getName())
                .phone(farmer.getPhone())
                .landSize(farmer.getLandSize())
                .mainCrop(farmer.getMainCrop())
                .irrigationType(farmer.getIrrigationType())
                .soilType(farmer.getSoilType())
                .farmingType(farmer.getFarmingType())
                .notes(farmer.getNotes())
                .active(farmer.isActive())
                .villageId(farmer.getVillage().getId())
                .villageName(farmer.getVillage().getName())
                .territoryId(farmer.getVillage().getTerritory().getId())
                .territoryName(farmer.getVillage().getTerritory().getName())
                .createdById(farmer.getCreatedBy().getId())
                .createdByName(farmer.getCreatedBy().getName())
                .createdAt(farmer.getCreatedAt())
                .updatedAt(farmer.getUpdatedAt())
                .build();
    }
}
