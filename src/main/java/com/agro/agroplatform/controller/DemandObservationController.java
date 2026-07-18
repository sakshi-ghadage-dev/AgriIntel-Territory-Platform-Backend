package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.DemandObservationRequest;
import com.agro.agroplatform.dto.response.DemandObservationResponse;
import com.agro.agroplatform.service.DemandObservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DemandObservationController {

    private final DemandObservationService demandObservationService;

    @GetMapping("/api/admin/demand-observations")
    public ResponseEntity<List<DemandObservationResponse>> getAllDemandObservations() {
        return ResponseEntity.ok(demandObservationService.getAllDemandObservations());
    }

    @GetMapping("/api/admin/demand-observations/{id}")
    public ResponseEntity<DemandObservationResponse> getDemandObservationById(@PathVariable Long id) {
        return ResponseEntity.ok(demandObservationService.getDemandObservationById(id));
    }

    @GetMapping("/api/officer/demand-observations/my")
    public ResponseEntity<List<DemandObservationResponse>> getMyDemandObservations(Authentication authentication) {
        return ResponseEntity.ok(demandObservationService.getMyDemandObservations(authentication.getName()));
    }

    @GetMapping("/api/officer/demand-observations/{id}")
    public ResponseEntity<DemandObservationResponse> getMyDemandObservationById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(demandObservationService.getMyDemandObservationById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/demand-observations")
    public ResponseEntity<DemandObservationResponse> createDemandObservation(@Valid @RequestBody DemandObservationRequest request, Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED).body(demandObservationService.createDemandObservation(request, authentication.getName()));
    }

    @PutMapping("/api/officer/demand-observations/{id}")
    public ResponseEntity<DemandObservationResponse> updateDemandObservation(@PathVariable Long id, @Valid @RequestBody DemandObservationRequest request, Authentication authentication) {
        return ResponseEntity.ok(demandObservationService.updateDemandObservation(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/demand-observations/{id}")
    public ResponseEntity<Void> deleteDemandObservation(@PathVariable Long id, Authentication authentication) {
        demandObservationService.deleteDemandObservation(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
