package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.DemandObservationRequest;
import com.agro.agroplatform.dto.response.DemandObservationResponse;
import com.agro.agroplatform.entity.*;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.*;
import com.agro.agroplatform.service.DemandObservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DemandObservationServiceImpl implements DemandObservationService {

    private static final String FARMER = "FARMER";
    private static final String DEALER = "DEALER";

    private final DemandObservationRepository demandObservationRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final VisitRepository visitRepository;
    private final UserRepository userRepository;

    @Override
    public List<DemandObservationResponse> getAllDemandObservations() {
        return demandObservationRepository.findAllByOrderByCreatedAtDesc().stream().map(this::mapToResponse).toList();
    }

    @Override
    public DemandObservationResponse getDemandObservationById(Long id) {
        return mapToResponse(demandObservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demand observation not found.")));
    }

    @Override
    public List<DemandObservationResponse> getMyDemandObservations(String officerEmail) {
        return demandObservationRepository.findByRecordedByEmailOrderByCreatedAtDesc(officerEmail)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public DemandObservationResponse getMyDemandObservationById(Long id, String officerEmail) {
        return mapToResponse(getMyDemandObservationOrThrow(id, officerEmail));
    }

    @Override
    public DemandObservationResponse createDemandObservation(DemandObservationRequest request, String officerEmail) {
        User officer = getOfficerOrThrow(officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        DemandObservation observation = DemandObservation.builder()
                .contactType(target.contactType())
                .farmer(target.farmer())
                .dealer(target.dealer())
                .visit(visit)
                .village(target.village())
                .recordedBy(officer)
                .productName(request.getProductName())
                .category(request.getCategory())
                .estimatedQuantity(request.getEstimatedQuantity())
                .urgency(request.getUrgency() != null ? request.getUrgency().trim().toUpperCase() : null)
                .notes(request.getNotes())
                .active(true)
                .build();

        return mapToResponse(demandObservationRepository.save(observation));
    }

    @Override
    public DemandObservationResponse updateDemandObservation(Long id, DemandObservationRequest request, String officerEmail) {
        DemandObservation observation = getMyDemandObservationOrThrow(id, officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        observation.setContactType(target.contactType());
        observation.setFarmer(target.farmer());
        observation.setDealer(target.dealer());
        observation.setVisit(visit);
        observation.setVillage(target.village());
        observation.setProductName(request.getProductName());
        observation.setCategory(request.getCategory());
        observation.setEstimatedQuantity(request.getEstimatedQuantity());
        observation.setUrgency(request.getUrgency() != null ? request.getUrgency().trim().toUpperCase() : null);
        observation.setNotes(request.getNotes());

        return mapToResponse(demandObservationRepository.save(observation));
    }

    @Override
    public void deleteDemandObservation(Long id, String officerEmail) {
        demandObservationRepository.delete(getMyDemandObservationOrThrow(id, officerEmail));
    }

    private DemandObservation getMyDemandObservationOrThrow(Long id, String officerEmail) {
        return demandObservationRepository.findByIdAndRecordedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Demand observation not found."));
    }

    private User getOfficerOrThrow(String officerEmail) {
        return userRepository.findByEmail(officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private Target resolveTarget(String contactTypeValue, Long farmerId, Long dealerId, String officerEmail) {
        String contactType = contactTypeValue.trim().toUpperCase();
        if (FARMER.equals(contactType)) {
            Farmer farmer = farmerRepository.findByIdAndCreatedByEmail(farmerId, officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));
            return new Target(FARMER, farmer, null, farmer.getVillage());
        }
        if (DEALER.equals(contactType)) {
            Dealer dealer = dealerRepository.findByIdAndCreatedByEmail(dealerId, officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));
            return new Target(DEALER, null, dealer, dealer.getVillage());
        }
        throw new BadRequestException("Contact type must be FARMER or DEALER.");
    }

    private Visit resolveVisit(Long visitId, String officerEmail, Target target) {
        if (visitId == null) return null;
        Visit visit = visitRepository.findByIdAndVisitedByEmail(visitId, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found."));
        if (!visit.getContactType().equals(target.contactType())) throw new BadRequestException("Visit contact type does not match.");
        if (FARMER.equals(target.contactType()) && (visit.getFarmer() == null || !visit.getFarmer().getId().equals(target.farmer().getId()))) throw new BadRequestException("Visit does not belong to this farmer.");
        if (DEALER.equals(target.contactType()) && (visit.getDealer() == null || !visit.getDealer().getId().equals(target.dealer().getId()))) throw new BadRequestException("Visit does not belong to this dealer.");
        return visit;
    }

    private DemandObservationResponse mapToResponse(DemandObservation observation) {
        Farmer farmer = observation.getFarmer();
        Dealer dealer = observation.getDealer();
        Village village = observation.getVillage();
        return DemandObservationResponse.builder()
                .id(observation.getId()).contactType(observation.getContactType())
                .farmerId(farmer != null ? farmer.getId() : null).farmerName(farmer != null ? farmer.getName() : null)
                .dealerId(dealer != null ? dealer.getId() : null).dealerName(dealer != null ? dealer.getOwnerName() : null).dealerShopName(dealer != null ? dealer.getShopName() : null)
                .visitId(observation.getVisit() != null ? observation.getVisit().getId() : null)
                .villageId(village.getId()).villageName(village.getName()).territoryId(village.getTerritory().getId()).territoryName(village.getTerritory().getName())
                .recordedById(observation.getRecordedBy().getId()).recordedByName(observation.getRecordedBy().getName())
                .productName(observation.getProductName()).category(observation.getCategory()).estimatedQuantity(observation.getEstimatedQuantity()).urgency(observation.getUrgency()).notes(observation.getNotes())
                .active(observation.isActive()).createdAt(observation.getCreatedAt()).updatedAt(observation.getUpdatedAt()).build();
    }

    private record Target(String contactType, Farmer farmer, Dealer dealer, Village village) {
    }
}
