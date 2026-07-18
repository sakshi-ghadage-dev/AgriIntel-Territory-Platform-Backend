package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.FeedbackRequest;
import com.agro.agroplatform.dto.response.FeedbackResponse;

import java.util.List;

public interface FeedbackService {

    List<FeedbackResponse> getAllFeedback();

    FeedbackResponse getFeedbackById(Long id);

    List<FeedbackResponse> getMyFeedback(String officerEmail);

    FeedbackResponse getMyFeedbackById(Long id, String officerEmail);

    FeedbackResponse createFeedback(FeedbackRequest request, String officerEmail);

    FeedbackResponse updateFeedback(Long id, FeedbackRequest request, String officerEmail);

    void deleteFeedback(Long id, String officerEmail);
}
