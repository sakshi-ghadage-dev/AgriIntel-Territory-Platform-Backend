package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.DealerRequest;
import com.agro.agroplatform.dto.response.DealerResponse;
import com.agro.agroplatform.entity.Dealer;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.entity.Village;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.DuplicateResourceException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.DealerRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.repository.VillageRepository;
import com.agro.agroplatform.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DealerServiceImpl implements DealerService {

    private final DealerRepository dealerRepository;
    private final VillageRepository villageRepository;
    private final UserRepository userRepository;

    @Override
    public List<DealerResponse> getAllDealers() {
        return dealerRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public DealerResponse getDealerById(Long id) {
        return mapToResponse(getDealerOrThrow(id));
    }

    @Override
    public List<DealerResponse> getMyDealers(String officerEmail) {
        return dealerRepository.findByCreatedByEmailOrderByCreatedAtDesc(officerEmail)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public DealerResponse getMyDealerById(Long id, String officerEmail) {
        return mapToResponse(getMyDealerOrThrow(id, officerEmail));
    }

    @Override
    public DealerResponse createDealer(DealerRequest request, String officerEmail) {
        if (dealerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Dealer phone number already exists.");
        }

        Village village = getAssignedVillageOrThrow(request.getVillageId(), officerEmail);
        User officer = getOfficerOrThrow(officerEmail);

        Dealer dealer = Dealer.builder()
                .ownerName(request.getOwnerName())
                .shopName(request.getShopName())
                .phone(request.getPhone())
                .address(request.getAddress())
                .influenceLevel(request.getInfluenceLevel())
                .marketPosition(request.getMarketPosition())
                .productsSold(request.getProductsSold())
                .notes(request.getNotes())
                .village(village)
                .createdBy(officer)
                .active(true)
                .build();

        return mapToResponse(dealerRepository.save(dealer));
    }

    @Override
    public DealerResponse updateDealer(Long id, DealerRequest request, String officerEmail) {
        Dealer dealer = getMyDealerOrThrow(id, officerEmail);

        if (!dealer.getPhone().equals(request.getPhone()) && dealerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Dealer phone number already exists.");
        }

        Village village = getAssignedVillageOrThrow(request.getVillageId(), officerEmail);

        dealer.setOwnerName(request.getOwnerName());
        dealer.setShopName(request.getShopName());
        dealer.setPhone(request.getPhone());
        dealer.setAddress(request.getAddress());
        dealer.setInfluenceLevel(request.getInfluenceLevel());
        dealer.setMarketPosition(request.getMarketPosition());
        dealer.setProductsSold(request.getProductsSold());
        dealer.setNotes(request.getNotes());
        dealer.setVillage(village);

        return mapToResponse(dealerRepository.save(dealer));
    }

    @Override
    public void deleteDealer(Long id, String officerEmail) {
        Dealer dealer = getMyDealerOrThrow(id, officerEmail);
        dealerRepository.delete(dealer);
    }

    private Dealer getDealerOrThrow(Long id) {
        return dealerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));
    }

    private Dealer getMyDealerOrThrow(Long id, String officerEmail) {
        return dealerRepository.findByIdAndCreatedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));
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

    private DealerResponse mapToResponse(Dealer dealer) {
        return DealerResponse.builder()
                .id(dealer.getId())
                .ownerName(dealer.getOwnerName())
                .shopName(dealer.getShopName())
                .phone(dealer.getPhone())
                .address(dealer.getAddress())
                .influenceLevel(dealer.getInfluenceLevel())
                .marketPosition(dealer.getMarketPosition())
                .productsSold(dealer.getProductsSold())
                .notes(dealer.getNotes())
                .active(dealer.isActive())
                .villageId(dealer.getVillage().getId())
                .villageName(dealer.getVillage().getName())
                .territoryId(dealer.getVillage().getTerritory().getId())
                .territoryName(dealer.getVillage().getTerritory().getName())
                .createdById(dealer.getCreatedBy().getId())
                .createdByName(dealer.getCreatedBy().getName())
                .createdAt(dealer.getCreatedAt())
                .updatedAt(dealer.getUpdatedAt())
                .build();
    }
}
