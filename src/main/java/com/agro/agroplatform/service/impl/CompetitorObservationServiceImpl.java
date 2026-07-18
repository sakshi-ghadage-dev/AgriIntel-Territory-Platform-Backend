package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.CompetitorObservationRequest;
import com.agro.agroplatform.dto.response.CompetitorObservationResponse;
import com.agro.agroplatform.entity.*;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.*;
import com.agro.agroplatform.service.CompetitorObservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompetitorObservationServiceImpl implements CompetitorObservationService {

    private static final String FARMER = "FARMER";
    private static final String DEALER = "DEALER";

    private final CompetitorObservationRepository competitorObservationRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final VisitRepository visitRepository;
    private final UserRepository userRepository;

    @Override
    public List<CompetitorObservationResponse> getAllCompetitorObservations() {
        return competitorObservationRepository.findAllByOrderByCreatedAtDesc().stream().map(this::mapToResponse).toList();
    }

    @Override
    public CompetitorObservationResponse getCompetitorObservationById(Long id) {
        return mapToResponse(competitorObservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Competitor observation not found.")));
    }

    @Override
    public List<CompetitorObservationResponse> getMyCompetitorObservations(String officerEmail) {
        return competitorObservationRepository.findByRecordedByEmailOrderByCreatedAtDesc(officerEmail)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public CompetitorObservationResponse getMyCompetitorObservationById(Long id, String officerEmail) {
        return mapToResponse(getMyCompetitorObservationOrThrow(id, officerEmail));
    }

    @Override
    public CompetitorObservationResponse createCompetitorObservation(CompetitorObservationRequest request, String officerEmail) {
        User officer = getOfficerOrThrow(officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        CompetitorObservation observation = CompetitorObservation.builder()
                .contactType(target.contactType()).farmer(target.farmer()).dealer(target.dealer()).visit(visit).village(target.village()).recordedBy(officer)
                .competitorName(request.getCompetitorName()).productName(request.getProductName()).activityType(request.getActivityType()).priceOffer(request.getPriceOffer()).observation(request.getObservation())
                .active(true).build();

        return mapToResponse(competitorObservationRepository.save(observation));
    }

    @Override
    public CompetitorObservationResponse updateCompetitorObservation(Long id, CompetitorObservationRequest request, String officerEmail) {
        CompetitorObservation observation = getMyCompetitorObservationOrThrow(id, officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        observation.setContactType(target.contactType());
        observation.setFarmer(target.farmer());
        observation.setDealer(target.dealer());
        observation.setVisit(visit);
        observation.setVillage(target.village());
        observation.setCompetitorName(request.getCompetitorName());
        observation.setProductName(request.getProductName());
        observation.setActivityType(request.getActivityType());
        observation.setPriceOffer(request.getPriceOffer());
        observation.setObservation(request.getObservation());

        return mapToResponse(competitorObservationRepository.save(observation));
    }

    @Override
    public void deleteCompetitorObservation(Long id, String officerEmail) {
        competitorObservationRepository.delete(getMyCompetitorObservationOrThrow(id, officerEmail));
    }

    private CompetitorObservation getMyCompetitorObservationOrThrow(Long id, String officerEmail) {
        return competitorObservationRepository.findByIdAndRecordedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Competitor observation not found."));
    }

    private User getOfficerOrThrow(String officerEmail) {
        return userRepository.findByEmail(officerEmail).orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private Target resolveTarget(String contactTypeValue, Long farmerId, Long dealerId, String officerEmail) {
        String contactType = contactTypeValue.trim().toUpperCase();
        if (FARMER.equals(contactType)) {
            Farmer farmer = farmerRepository.findByIdAndCreatedByEmail(farmerId, officerEmail).orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));
            return new Target(FARMER, farmer, null, farmer.getVillage());
        }
        if (DEALER.equals(contactType)) {
            Dealer dealer = dealerRepository.findByIdAndCreatedByEmail(dealerId, officerEmail).orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));
            return new Target(DEALER, null, dealer, dealer.getVillage());
        }
        throw new BadRequestException("Contact type must be FARMER or DEALER.");
    }

    private Visit resolveVisit(Long visitId, String officerEmail, Target target) {
        if (visitId == null) return null;
        Visit visit = visitRepository.findByIdAndVisitedByEmail(visitId, officerEmail).orElseThrow(() -> new ResourceNotFoundException("Visit not found."));
        if (!visit.getContactType().equals(target.contactType())) throw new BadRequestException("Visit contact type does not match.");
        if (FARMER.equals(target.contactType()) && (visit.getFarmer() == null || !visit.getFarmer().getId().equals(target.farmer().getId()))) throw new BadRequestException("Visit does not belong to this farmer.");
        if (DEALER.equals(target.contactType()) && (visit.getDealer() == null || !visit.getDealer().getId().equals(target.dealer().getId()))) throw new BadRequestException("Visit does not belong to this dealer.");
        return visit;
    }

    private CompetitorObservationResponse mapToResponse(CompetitorObservation observation) {
        Farmer farmer = observation.getFarmer();
        Dealer dealer = observation.getDealer();
        Village village = observation.getVillage();
        return CompetitorObservationResponse.builder()
                .id(observation.getId()).contactType(observation.getContactType())
                .farmerId(farmer != null ? farmer.getId() : null).farmerName(farmer != null ? farmer.getName() : null)
                .dealerId(dealer != null ? dealer.getId() : null).dealerName(dealer != null ? dealer.getOwnerName() : null).dealerShopName(dealer != null ? dealer.getShopName() : null)
                .visitId(observation.getVisit() != null ? observation.getVisit().getId() : null)
                .villageId(village.getId()).villageName(village.getName()).territoryId(village.getTerritory().getId()).territoryName(village.getTerritory().getName())
                .recordedById(observation.getRecordedBy().getId()).recordedByName(observation.getRecordedBy().getName())
                .competitorName(observation.getCompetitorName()).productName(observation.getProductName()).activityType(observation.getActivityType()).priceOffer(observation.getPriceOffer()).observation(observation.getObservation())
                .active(observation.isActive()).createdAt(observation.getCreatedAt()).updatedAt(observation.getUpdatedAt()).build();
    }

    private record Target(String contactType, Farmer farmer, Dealer dealer, Village village) {
    }
}
