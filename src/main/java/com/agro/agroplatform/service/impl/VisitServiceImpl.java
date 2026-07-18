package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.VisitRequest;
import com.agro.agroplatform.dto.response.VisitResponse;
import com.agro.agroplatform.entity.Dealer;
import com.agro.agroplatform.entity.Farmer;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.entity.Village;
import com.agro.agroplatform.entity.Visit;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.DealerRepository;
import com.agro.agroplatform.repository.FarmerRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.repository.VisitRepository;
import com.agro.agroplatform.service.VisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VisitServiceImpl implements VisitService {

    private static final String FARMER = "FARMER";
    private static final String DEALER = "DEALER";

    private final VisitRepository visitRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final UserRepository userRepository;

    @Override
    public List<VisitResponse> getAllVisits() {
        return visitRepository.findAllByOrderByVisitDateDescCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public VisitResponse getVisitById(Long id) {
        return mapToResponse(getVisitOrThrow(id));
    }

    @Override
    public List<VisitResponse> getMyVisits(String officerEmail) {
        return visitRepository.findByVisitedByEmailOrderByVisitDateDescCreatedAtDesc(officerEmail)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<VisitResponse> getMyVisitsByDate(String officerEmail, LocalDate visitDate) {
        return visitRepository.findByVisitedByEmailAndVisitDateOrderByCreatedAtDesc(officerEmail, visitDate)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public VisitResponse getMyVisitById(Long id, String officerEmail) {
        return mapToResponse(getMyVisitOrThrow(id, officerEmail));
    }

    @Override
    public VisitResponse createVisit(VisitRequest request, String officerEmail) {
        User officer = getOfficerOrThrow(officerEmail);
        VisitTarget target = resolveTarget(request, officerEmail);

        Visit visit = Visit.builder()
                .contactType(target.contactType())
                .farmer(target.farmer())
                .dealer(target.dealer())
                .village(target.village())
                .visitedBy(officer)
                .visitDate(request.getVisitDate())
                .visitTime(request.getVisitTime())
                .visitType(request.getVisitType())
                .purpose(request.getPurpose())
                .notes(request.getNotes())
                .feedback(request.getFeedback())
                .demandObservation(request.getDemandObservation())
                .competitorObservation(request.getCompetitorObservation())
                .followUpRequired(request.isFollowUpRequired())
                .followUpDate(request.getFollowUpDate())
                .followUpNotes(request.getFollowUpNotes())
                .active(true)
                .build();

        validateFollowUp(visit);

        return mapToResponse(visitRepository.save(visit));
    }

    @Override
    public VisitResponse updateVisit(Long id, VisitRequest request, String officerEmail) {
        Visit visit = getMyVisitOrThrow(id, officerEmail);
        VisitTarget target = resolveTarget(request, officerEmail);

        visit.setContactType(target.contactType());
        visit.setFarmer(target.farmer());
        visit.setDealer(target.dealer());
        visit.setVillage(target.village());
        visit.setVisitDate(request.getVisitDate());
        visit.setVisitTime(request.getVisitTime());
        visit.setVisitType(request.getVisitType());
        visit.setPurpose(request.getPurpose());
        visit.setNotes(request.getNotes());
        visit.setFeedback(request.getFeedback());
        visit.setDemandObservation(request.getDemandObservation());
        visit.setCompetitorObservation(request.getCompetitorObservation());
        visit.setFollowUpRequired(request.isFollowUpRequired());
        visit.setFollowUpDate(request.getFollowUpDate());
        visit.setFollowUpNotes(request.getFollowUpNotes());

        validateFollowUp(visit);

        return mapToResponse(visitRepository.save(visit));
    }

    @Override
    public void deleteVisit(Long id, String officerEmail) {
        Visit visit = getMyVisitOrThrow(id, officerEmail);
        visitRepository.delete(visit);
    }

    private Visit getVisitOrThrow(Long id) {
        return visitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found."));
    }

    private Visit getMyVisitOrThrow(Long id, String officerEmail) {
        return visitRepository.findByIdAndVisitedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found."));
    }

    private User getOfficerOrThrow(String officerEmail) {
        return userRepository.findByEmail(officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private VisitTarget resolveTarget(VisitRequest request, String officerEmail) {
        String contactType = request.getContactType().trim().toUpperCase();

        if (FARMER.equals(contactType)) {
            Farmer farmer = farmerRepository.findByIdAndCreatedByEmail(request.getFarmerId(), officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));

            return new VisitTarget(FARMER, farmer, null, farmer.getVillage());
        }

        if (DEALER.equals(contactType)) {
            Dealer dealer = dealerRepository.findByIdAndCreatedByEmail(request.getDealerId(), officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));

            return new VisitTarget(DEALER, null, dealer, dealer.getVillage());
        }

        throw new BadRequestException("Contact type must be FARMER or DEALER.");
    }

    private void validateFollowUp(Visit visit) {
        if (visit.isFollowUpRequired() && visit.getFollowUpDate() == null) {
            throw new BadRequestException("Follow-up date is required when follow-up is required.");
        }
    }

    private VisitResponse mapToResponse(Visit visit) {
        Farmer farmer = visit.getFarmer();
        Dealer dealer = visit.getDealer();
        Village village = visit.getVillage();

        return VisitResponse.builder()
                .id(visit.getId())
                .contactType(visit.getContactType())
                .farmerId(farmer != null ? farmer.getId() : null)
                .farmerName(farmer != null ? farmer.getName() : null)
                .dealerId(dealer != null ? dealer.getId() : null)
                .dealerName(dealer != null ? dealer.getOwnerName() : null)
                .dealerShopName(dealer != null ? dealer.getShopName() : null)
                .villageId(village.getId())
                .villageName(village.getName())
                .territoryId(village.getTerritory().getId())
                .territoryName(village.getTerritory().getName())
                .visitedById(visit.getVisitedBy().getId())
                .visitedByName(visit.getVisitedBy().getName())
                .visitDate(visit.getVisitDate())
                .visitTime(visit.getVisitTime())
                .visitType(visit.getVisitType())
                .purpose(visit.getPurpose())
                .notes(visit.getNotes())
                .feedback(visit.getFeedback())
                .demandObservation(visit.getDemandObservation())
                .competitorObservation(visit.getCompetitorObservation())
                .followUpRequired(visit.isFollowUpRequired())
                .followUpDate(visit.getFollowUpDate())
                .followUpNotes(visit.getFollowUpNotes())
                .active(visit.isActive())
                .createdAt(visit.getCreatedAt())
                .updatedAt(visit.getUpdatedAt())
                .build();
    }

    private record VisitTarget(String contactType, Farmer farmer, Dealer dealer, Village village) {
    }
}
