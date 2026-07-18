package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.FarmerRequest;
import com.agro.agroplatform.dto.response.FarmerResponse;
import com.agro.agroplatform.service.FarmerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FarmerController {

    private final FarmerService farmerService;

    @GetMapping("/api/admin/farmers")
    public ResponseEntity<List<FarmerResponse>> getAllFarmers() {
        return ResponseEntity.ok(farmerService.getAllFarmers());
    }

    @GetMapping("/api/admin/farmers/{id}")
    public ResponseEntity<FarmerResponse> getFarmerById(@PathVariable Long id) {
        return ResponseEntity.ok(farmerService.getFarmerById(id));
    }

    @GetMapping("/api/officer/farmers/my")
    public ResponseEntity<List<FarmerResponse>> getMyFarmers(Authentication authentication) {
        return ResponseEntity.ok(farmerService.getMyFarmers(authentication.getName()));
    }

    @GetMapping("/api/officer/farmers/{id}")
    public ResponseEntity<FarmerResponse> getMyFarmerById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(farmerService.getMyFarmerById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/farmers")
    public ResponseEntity<FarmerResponse> createFarmer(
            @Valid @RequestBody FarmerRequest request,
            Authentication authentication) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(farmerService.createFarmer(request, authentication.getName()));
    }

    @PutMapping("/api/officer/farmers/{id}")
    public ResponseEntity<FarmerResponse> updateFarmer(
            @PathVariable Long id,
            @Valid @RequestBody FarmerRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(farmerService.updateFarmer(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/farmers/{id}")
    public ResponseEntity<Void> deleteFarmer(
            @PathVariable Long id,
            Authentication authentication) {

        farmerService.deleteFarmer(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
