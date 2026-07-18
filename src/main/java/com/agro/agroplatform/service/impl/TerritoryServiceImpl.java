package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.TerritoryRequest;
import com.agro.agroplatform.dto.response.OfficerResponse;
import com.agro.agroplatform.dto.response.TerritoryResponse;
import com.agro.agroplatform.entity.Territory;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.enums.Role;
import com.agro.agroplatform.exception.DuplicateResourceException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.TerritoryRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.service.TerritoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TerritoryServiceImpl implements TerritoryService {

    private final TerritoryRepository territoryRepository;
    private final UserRepository userRepository;

    @Override
    public List<TerritoryResponse> getAllTerritories() {
        return territoryRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TerritoryResponse getTerritoryById(Long id) {
        return mapToResponse(getTerritoryOrThrow(id));
    }

    @Override
    public TerritoryResponse createTerritory(TerritoryRequest request) {
        if (territoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Territory name already exists.");
        }

        Territory territory = Territory.builder()
                .name(request.getName())
                .district(request.getDistrict())
                .state(request.getState())
                .description(request.getDescription())
                .active(true)
                .build();

        return mapToResponse(territoryRepository.save(territory));
    }

    @Override
    public TerritoryResponse updateTerritory(Long id, TerritoryRequest request) {
        Territory territory = getTerritoryOrThrow(id);

        if (!territory.getName().equalsIgnoreCase(request.getName())
                && territoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Territory name already exists.");
        }

        territory.setName(request.getName());
        territory.setDistrict(request.getDistrict());
        territory.setState(request.getState());
        territory.setDescription(request.getDescription());

        return mapToResponse(territoryRepository.save(territory));
    }

    @Override
    public void deleteTerritory(Long id) {
        Territory territory = getTerritoryOrThrow(id);
        territoryRepository.delete(territory);
    }

    @Override
    public TerritoryResponse assignOfficer(Long territoryId, Long officerId) {
        Territory territory = getTerritoryOrThrow(territoryId);
        User officer = getFieldOfficerOrThrow(officerId);

        territory.getAssignedOfficers().add(officer);

        return mapToResponse(territoryRepository.save(territory));
    }

    @Override
    public TerritoryResponse removeOfficer(Long territoryId, Long officerId) {
        Territory territory = getTerritoryOrThrow(territoryId);
        User officer = getFieldOfficerOrThrow(officerId);

        territory.getAssignedOfficers().removeIf(assignedOfficer ->
                assignedOfficer.getId().equals(officer.getId()));

        return mapToResponse(territoryRepository.save(territory));
    }

    @Override
    public List<TerritoryResponse> getTerritoriesByOfficer(Long officerId) {
        User officer = getFieldOfficerOrThrow(officerId);

        return territoryRepository.findByAssignedOfficersEmailOrderByCreatedAtDesc(officer.getEmail())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<TerritoryResponse> getMyTerritories(String email) {
        return territoryRepository.findByAssignedOfficersEmailOrderByCreatedAtDesc(email)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Territory getTerritoryOrThrow(Long id) {
        return territoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Territory not found."));
    }

    private User getFieldOfficerOrThrow(Long officerId) {
        return userRepository.findByIdAndRole(officerId, Role.FIELD_OFFICER)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private TerritoryResponse mapToResponse(Territory territory) {
        List<OfficerResponse> assignedOfficers = territory.getAssignedOfficers()
                .stream()
                .sorted(Comparator.comparing(User::getName))
                .map(this::mapOfficerToResponse)
                .toList();

        return TerritoryResponse.builder()
                .id(territory.getId())
                .name(territory.getName())
                .district(territory.getDistrict())
                .state(territory.getState())
                .description(territory.getDescription())
                .active(territory.isActive())
                .villageCount(territory.getVillages().size())
                .assignedOfficers(assignedOfficers)
                .createdAt(territory.getCreatedAt())
                .updatedAt(territory.getUpdatedAt())
                .build();
    }

    private OfficerResponse mapOfficerToResponse(User officer) {
        return OfficerResponse.builder()
                .id(officer.getId())
                .name(officer.getName())
                .email(officer.getEmail())
                .phone(officer.getPhone())
                .active(officer.isActive())
                .createdAt(officer.getCreatedAt())
                .updatedAt(officer.getUpdatedAt())
                .build();
    }
}
