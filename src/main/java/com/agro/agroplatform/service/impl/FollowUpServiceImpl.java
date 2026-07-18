package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.FollowUpRequest;
import com.agro.agroplatform.dto.request.FollowUpStatusRequest;
import com.agro.agroplatform.dto.response.FollowUpResponse;
import com.agro.agroplatform.entity.Dealer;
import com.agro.agroplatform.entity.Farmer;
import com.agro.agroplatform.entity.FollowUp;
import com.agro.agroplatform.entity.User;
import com.agro.agroplatform.entity.Village;
import com.agro.agroplatform.entity.Visit;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.DealerRepository;
import com.agro.agroplatform.repository.FarmerRepository;
import com.agro.agroplatform.repository.FollowUpRepository;
import com.agro.agroplatform.repository.UserRepository;
import com.agro.agroplatform.repository.VisitRepository;
import com.agro.agroplatform.service.FollowUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FollowUpServiceImpl implements FollowUpService {

    private static final String FARMER = "FARMER";
    private static final String DEALER = "DEALER";
    private static final String PENDING = "PENDING";
    private static final String COMPLETED = "COMPLETED";

    private final FollowUpRepository followUpRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final VisitRepository visitRepository;
    private final UserRepository userRepository;

    @Override
    public List<FollowUpResponse> getAllFollowUps() {
        return followUpRepository.findAllByOrderByDueDateAscCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public FollowUpResponse getFollowUpById(Long id) {
        return mapToResponse(getFollowUpOrThrow(id));
    }

    @Override
    public List<FollowUpResponse> getMyFollowUps(String officerEmail, String status, boolean overdue) {
        if (overdue) {
            return followUpRepository
                    .findByAssignedToEmailAndDueDateBeforeAndStatusNotOrderByDueDateAsc(
                            officerEmail,
                            LocalDate.now(),
                            COMPLETED
                    )
                    .stream()
                    .map(this::mapToResponse)
                    .toList();
        }

        if (status != null && !status.isBlank()) {
            return followUpRepository
                    .findByAssignedToEmailAndStatusOrderByDueDateAscCreatedAtDesc(
                            officerEmail,
                            normalizeStatus(status)
                    )
                    .stream()
                    .map(this::mapToResponse)
                    .toList();
        }

        return followUpRepository.findByAssignedToEmailOrderByDueDateAscCreatedAtDesc(officerEmail)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public FollowUpResponse getMyFollowUpById(Long id, String officerEmail) {
        return mapToResponse(getMyFollowUpOrThrow(id, officerEmail));
    }

    @Override
    public FollowUpResponse createFollowUp(FollowUpRequest request, String officerEmail) {
        User officer = getOfficerOrThrow(officerEmail);
        FollowUpTarget target = resolveTarget(request, officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        FollowUp followUp = FollowUp.builder()
                .contactType(target.contactType())
                .farmer(target.farmer())
                .dealer(target.dealer())
                .visit(visit)
                .village(target.village())
                .assignedTo(officer)
                .dueDate(request.getDueDate())
                .reason(request.getReason())
                .priority(normalizePriority(request.getPriority()))
                .status(PENDING)
                .active(true)
                .build();

        return mapToResponse(followUpRepository.save(followUp));
    }

    @Override
    public FollowUpResponse updateFollowUp(Long id, FollowUpRequest request, String officerEmail) {
        FollowUp followUp = getMyFollowUpOrThrow(id, officerEmail);
        FollowUpTarget target = resolveTarget(request, officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        followUp.setContactType(target.contactType());
        followUp.setFarmer(target.farmer());
        followUp.setDealer(target.dealer());
        followUp.setVisit(visit);
        followUp.setVillage(target.village());
        followUp.setDueDate(request.getDueDate());
        followUp.setReason(request.getReason());
        followUp.setPriority(normalizePriority(request.getPriority()));

        return mapToResponse(followUpRepository.save(followUp));
    }

    @Override
    public FollowUpResponse updateStatus(Long id, FollowUpStatusRequest request, String officerEmail) {
        FollowUp followUp = getMyFollowUpOrThrow(id, officerEmail);
        String status = normalizeStatus(request.getStatus());

        followUp.setStatus(status);
        followUp.setCompletionNotes(request.getCompletionNotes());

        if (COMPLETED.equals(status)) {
            followUp.setCompletedAt(LocalDateTime.now());
        } else {
            followUp.setCompletedAt(null);
        }

        return mapToResponse(followUpRepository.save(followUp));
    }

    @Override
    public void deleteFollowUp(Long id, String officerEmail) {
        FollowUp followUp = getMyFollowUpOrThrow(id, officerEmail);
        followUpRepository.delete(followUp);
    }

    private FollowUp getFollowUpOrThrow(Long id) {
        return followUpRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Follow-up not found."));
    }

    private FollowUp getMyFollowUpOrThrow(Long id, String officerEmail) {
        return followUpRepository.findByIdAndAssignedToEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Follow-up not found."));
    }

    private User getOfficerOrThrow(String officerEmail) {
        return userRepository.findByEmail(officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Field officer not found."));
    }

    private FollowUpTarget resolveTarget(FollowUpRequest request, String officerEmail) {
        String contactType = request.getContactType().trim().toUpperCase();

        if (FARMER.equals(contactType)) {
            Farmer farmer = farmerRepository.findByIdAndCreatedByEmail(request.getFarmerId(), officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Farmer not found."));

            return new FollowUpTarget(FARMER, farmer, null, farmer.getVillage());
        }

        if (DEALER.equals(contactType)) {
            Dealer dealer = dealerRepository.findByIdAndCreatedByEmail(request.getDealerId(), officerEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Dealer not found."));

            return new FollowUpTarget(DEALER, null, dealer, dealer.getVillage());
        }

        throw new BadRequestException("Contact type must be FARMER or DEALER.");
    }

    private Visit resolveVisit(Long visitId, String officerEmail, FollowUpTarget target) {
        if (visitId == null) {
            return null;
        }

        Visit visit = visitRepository.findByIdAndVisitedByEmail(visitId, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found."));

        if (!visit.getContactType().equals(target.contactType())) {
            throw new BadRequestException("Visit contact type does not match follow-up contact type.");
        }

        if (FARMER.equals(target.contactType())
                && (visit.getFarmer() == null || !visit.getFarmer().getId().equals(target.farmer().getId()))) {
            throw new BadRequestException("Visit does not belong to this farmer.");
        }

        if (DEALER.equals(target.contactType())
                && (visit.getDealer() == null || !visit.getDealer().getId().equals(target.dealer().getId()))) {
            throw new BadRequestException("Visit does not belong to this dealer.");
        }

        return visit;
    }

    private String normalizeStatus(String status) {
        String normalized = status.trim().toUpperCase();

        if (!PENDING.equals(normalized) && !COMPLETED.equals(normalized) && !"CANCELLED".equals(normalized)) {
            throw new BadRequestException("Status must be PENDING, COMPLETED, or CANCELLED.");
        }

        return normalized;
    }

    private String normalizePriority(String priority) {
        String normalized = priority.trim().toUpperCase();

        if (!"LOW".equals(normalized) && !"MEDIUM".equals(normalized) && !"HIGH".equals(normalized)) {
            throw new BadRequestException("Priority must be LOW, MEDIUM, or HIGH.");
        }

        return normalized;
    }

    private FollowUpResponse mapToResponse(FollowUp followUp) {
        Farmer farmer = followUp.getFarmer();
        Dealer dealer = followUp.getDealer();
        Village village = followUp.getVillage();

        return FollowUpResponse.builder()
                .id(followUp.getId())
                .contactType(followUp.getContactType())
                .farmerId(farmer != null ? farmer.getId() : null)
                .farmerName(farmer != null ? farmer.getName() : null)
                .dealerId(dealer != null ? dealer.getId() : null)
                .dealerName(dealer != null ? dealer.getOwnerName() : null)
                .dealerShopName(dealer != null ? dealer.getShopName() : null)
                .visitId(followUp.getVisit() != null ? followUp.getVisit().getId() : null)
                .villageId(village.getId())
                .villageName(village.getName())
                .territoryId(village.getTerritory().getId())
                .territoryName(village.getTerritory().getName())
                .assignedToId(followUp.getAssignedTo().getId())
                .assignedToName(followUp.getAssignedTo().getName())
                .dueDate(followUp.getDueDate())
                .reason(followUp.getReason())
                .priority(followUp.getPriority())
                .status(followUp.getStatus())
                .completionNotes(followUp.getCompletionNotes())
                .completedAt(followUp.getCompletedAt())
                .active(followUp.isActive())
                .createdAt(followUp.getCreatedAt())
                .updatedAt(followUp.getUpdatedAt())
                .build();
    }

    private record FollowUpTarget(String contactType, Farmer farmer, Dealer dealer, Village village) {
    }
}
