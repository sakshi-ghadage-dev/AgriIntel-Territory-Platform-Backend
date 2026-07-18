package com.agro.agroplatform.service.impl;

import com.agro.agroplatform.dto.request.FeedbackRequest;
import com.agro.agroplatform.dto.response.FeedbackResponse;
import com.agro.agroplatform.entity.*;
import com.agro.agroplatform.exception.BadRequestException;
import com.agro.agroplatform.exception.ResourceNotFoundException;
import com.agro.agroplatform.repository.*;
import com.agro.agroplatform.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FeedbackServiceImpl implements FeedbackService {

    private static final String FARMER = "FARMER";
    private static final String DEALER = "DEALER";

    private final FeedbackRepository feedbackRepository;
    private final FarmerRepository farmerRepository;
    private final DealerRepository dealerRepository;
    private final VisitRepository visitRepository;
    private final UserRepository userRepository;

    @Override
    public List<FeedbackResponse> getAllFeedback() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc().stream().map(this::mapToResponse).toList();
    }

    @Override
    public FeedbackResponse getFeedbackById(Long id) {
        return mapToResponse(feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found.")));
    }

    @Override
    public List<FeedbackResponse> getMyFeedback(String officerEmail) {
        return feedbackRepository.findByRecordedByEmailOrderByCreatedAtDesc(officerEmail)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public FeedbackResponse getMyFeedbackById(Long id, String officerEmail) {
        return mapToResponse(getMyFeedbackOrThrow(id, officerEmail));
    }

    @Override
    public FeedbackResponse createFeedback(FeedbackRequest request, String officerEmail) {
        User officer = getOfficerOrThrow(officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        Feedback feedback = Feedback.builder()
                .contactType(target.contactType())
                .farmer(target.farmer())
                .dealer(target.dealer())
                .visit(visit)
                .village(target.village())
                .recordedBy(officer)
                .feedbackType(request.getFeedbackType())
                .rating(request.getRating())
                .comments(request.getComments())
                .active(true)
                .build();

        return mapToResponse(feedbackRepository.save(feedback));
    }

    @Override
    public FeedbackResponse updateFeedback(Long id, FeedbackRequest request, String officerEmail) {
        Feedback feedback = getMyFeedbackOrThrow(id, officerEmail);
        Target target = resolveTarget(request.getContactType(), request.getFarmerId(), request.getDealerId(), officerEmail);
        Visit visit = resolveVisit(request.getVisitId(), officerEmail, target);

        feedback.setContactType(target.contactType());
        feedback.setFarmer(target.farmer());
        feedback.setDealer(target.dealer());
        feedback.setVisit(visit);
        feedback.setVillage(target.village());
        feedback.setFeedbackType(request.getFeedbackType());
        feedback.setRating(request.getRating());
        feedback.setComments(request.getComments());

        return mapToResponse(feedbackRepository.save(feedback));
    }

    @Override
    public void deleteFeedback(Long id, String officerEmail) {
        feedbackRepository.delete(getMyFeedbackOrThrow(id, officerEmail));
    }

    private Feedback getMyFeedbackOrThrow(Long id, String officerEmail) {
        return feedbackRepository.findByIdAndRecordedByEmail(id, officerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found."));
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
        validateVisitTarget(visit, target);
        return visit;
    }

    private void validateVisitTarget(Visit visit, Target target) {
        if (!visit.getContactType().equals(target.contactType())) {
            throw new BadRequestException("Visit contact type does not match.");
        }
        if (FARMER.equals(target.contactType())
                && (visit.getFarmer() == null || !visit.getFarmer().getId().equals(target.farmer().getId()))) {
            throw new BadRequestException("Visit does not belong to this farmer.");
        }
        if (DEALER.equals(target.contactType())
                && (visit.getDealer() == null || !visit.getDealer().getId().equals(target.dealer().getId()))) {
            throw new BadRequestException("Visit does not belong to this dealer.");
        }
    }

    private FeedbackResponse mapToResponse(Feedback feedback) {
        Farmer farmer = feedback.getFarmer();
        Dealer dealer = feedback.getDealer();
        Village village = feedback.getVillage();
        return FeedbackResponse.builder()
                .id(feedback.getId())
                .contactType(feedback.getContactType())
                .farmerId(farmer != null ? farmer.getId() : null)
                .farmerName(farmer != null ? farmer.getName() : null)
                .dealerId(dealer != null ? dealer.getId() : null)
                .dealerName(dealer != null ? dealer.getOwnerName() : null)
                .dealerShopName(dealer != null ? dealer.getShopName() : null)
                .visitId(feedback.getVisit() != null ? feedback.getVisit().getId() : null)
                .villageId(village.getId())
                .villageName(village.getName())
                .territoryId(village.getTerritory().getId())
                .territoryName(village.getTerritory().getName())
                .recordedById(feedback.getRecordedBy().getId())
                .recordedByName(feedback.getRecordedBy().getName())
                .feedbackType(feedback.getFeedbackType())
                .rating(feedback.getRating())
                .comments(feedback.getComments())
                .active(feedback.isActive())
                .createdAt(feedback.getCreatedAt())
                .updatedAt(feedback.getUpdatedAt())
                .build();
    }

    private record Target(String contactType, Farmer farmer, Dealer dealer, Village village) {
    }
}
