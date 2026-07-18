package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.FollowUpRequest;
import com.agro.agroplatform.dto.request.FollowUpStatusRequest;
import com.agro.agroplatform.dto.response.FollowUpResponse;
import com.agro.agroplatform.service.FollowUpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FollowUpController {

    private final FollowUpService followUpService;

    @GetMapping("/api/admin/follow-ups")
    public ResponseEntity<List<FollowUpResponse>> getAllFollowUps() {
        return ResponseEntity.ok(followUpService.getAllFollowUps());
    }

    @GetMapping("/api/admin/follow-ups/{id}")
    public ResponseEntity<FollowUpResponse> getFollowUpById(@PathVariable Long id) {
        return ResponseEntity.ok(followUpService.getFollowUpById(id));
    }

    @GetMapping("/api/officer/follow-ups/my")
    public ResponseEntity<List<FollowUpResponse>> getMyFollowUps(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "false") boolean overdue,
            Authentication authentication) {

        return ResponseEntity.ok(followUpService.getMyFollowUps(authentication.getName(), status, overdue));
    }

    @GetMapping("/api/officer/follow-ups/{id}")
    public ResponseEntity<FollowUpResponse> getMyFollowUpById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(followUpService.getMyFollowUpById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/follow-ups")
    public ResponseEntity<FollowUpResponse> createFollowUp(
            @Valid @RequestBody FollowUpRequest request,
            Authentication authentication) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(followUpService.createFollowUp(request, authentication.getName()));
    }

    @PutMapping("/api/officer/follow-ups/{id}")
    public ResponseEntity<FollowUpResponse> updateFollowUp(
            @PathVariable Long id,
            @Valid @RequestBody FollowUpRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(followUpService.updateFollowUp(id, request, authentication.getName()));
    }

    @PatchMapping("/api/officer/follow-ups/{id}/status")
    public ResponseEntity<FollowUpResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody FollowUpStatusRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(followUpService.updateStatus(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/follow-ups/{id}")
    public ResponseEntity<Void> deleteFollowUp(
            @PathVariable Long id,
            Authentication authentication) {

        followUpService.deleteFollowUp(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
