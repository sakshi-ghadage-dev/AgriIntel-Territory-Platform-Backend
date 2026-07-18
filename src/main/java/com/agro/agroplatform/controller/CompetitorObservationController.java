package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.CompetitorObservationRequest;
import com.agro.agroplatform.dto.response.CompetitorObservationResponse;
import com.agro.agroplatform.service.CompetitorObservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CompetitorObservationController {

    private final CompetitorObservationService competitorObservationService;

    @GetMapping("/api/admin/competitor-observations")
    public ResponseEntity<List<CompetitorObservationResponse>> getAllCompetitorObservations() {
        return ResponseEntity.ok(competitorObservationService.getAllCompetitorObservations());
    }

    @GetMapping("/api/admin/competitor-observations/{id}")
    public ResponseEntity<CompetitorObservationResponse> getCompetitorObservationById(@PathVariable Long id) {
        return ResponseEntity.ok(competitorObservationService.getCompetitorObservationById(id));
    }

    @GetMapping("/api/officer/competitor-observations/my")
    public ResponseEntity<List<CompetitorObservationResponse>> getMyCompetitorObservations(Authentication authentication) {
        return ResponseEntity.ok(competitorObservationService.getMyCompetitorObservations(authentication.getName()));
    }

    @GetMapping("/api/officer/competitor-observations/{id}")
    public ResponseEntity<CompetitorObservationResponse> getMyCompetitorObservationById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(competitorObservationService.getMyCompetitorObservationById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/competitor-observations")
    public ResponseEntity<CompetitorObservationResponse> createCompetitorObservation(@Valid @RequestBody CompetitorObservationRequest request, Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED).body(competitorObservationService.createCompetitorObservation(request, authentication.getName()));
    }

    @PutMapping("/api/officer/competitor-observations/{id}")
    public ResponseEntity<CompetitorObservationResponse> updateCompetitorObservation(@PathVariable Long id, @Valid @RequestBody CompetitorObservationRequest request, Authentication authentication) {
        return ResponseEntity.ok(competitorObservationService.updateCompetitorObservation(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/competitor-observations/{id}")
    public ResponseEntity<Void> deleteCompetitorObservation(@PathVariable Long id, Authentication authentication) {
        competitorObservationService.deleteCompetitorObservation(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
