package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.FeedbackRequest;
import com.agro.agroplatform.dto.response.FeedbackResponse;
import com.agro.agroplatform.service.FeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    @GetMapping("/api/admin/feedback")
    public ResponseEntity<List<FeedbackResponse>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    @GetMapping("/api/admin/feedback/{id}")
    public ResponseEntity<FeedbackResponse> getFeedbackById(@PathVariable Long id) {
        return ResponseEntity.ok(feedbackService.getFeedbackById(id));
    }

    @GetMapping("/api/officer/feedback/my")
    public ResponseEntity<List<FeedbackResponse>> getMyFeedback(Authentication authentication) {
        return ResponseEntity.ok(feedbackService.getMyFeedback(authentication.getName()));
    }

    @GetMapping("/api/officer/feedback/{id}")
    public ResponseEntity<FeedbackResponse> getMyFeedbackById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(feedbackService.getMyFeedbackById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/feedback")
    public ResponseEntity<FeedbackResponse> createFeedback(@Valid @RequestBody FeedbackRequest request, Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED).body(feedbackService.createFeedback(request, authentication.getName()));
    }

    @PutMapping("/api/officer/feedback/{id}")
    public ResponseEntity<FeedbackResponse> updateFeedback(@PathVariable Long id, @Valid @RequestBody FeedbackRequest request, Authentication authentication) {
        return ResponseEntity.ok(feedbackService.updateFeedback(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/feedback/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id, Authentication authentication) {
        feedbackService.deleteFeedback(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
