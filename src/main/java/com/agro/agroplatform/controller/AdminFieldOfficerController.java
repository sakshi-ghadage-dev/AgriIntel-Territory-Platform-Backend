package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.OfficerRequest;
import com.agro.agroplatform.dto.request.OfficerUpdateRequest;
import com.agro.agroplatform.dto.request.ResetPasswordRequest;
import com.agro.agroplatform.dto.response.OfficerResponse;
import com.agro.agroplatform.service.FieldOfficerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/officers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdminFieldOfficerController {

    private final FieldOfficerService fieldOfficerService;

    @GetMapping
    public ResponseEntity<List<OfficerResponse>> getAllOfficers() {
        return ResponseEntity.ok(fieldOfficerService.getAllOfficers());
    }

    @PostMapping
    public ResponseEntity<OfficerResponse> createOfficer(
            @Valid @RequestBody OfficerRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(fieldOfficerService.createOfficer(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OfficerResponse> updateOfficer(
            @PathVariable Long id,
            @Valid @RequestBody OfficerUpdateRequest request) {

        return ResponseEntity.ok(fieldOfficerService.updateOfficer(id, request));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<OfficerResponse> deactivateOfficer(@PathVariable Long id) {
        return ResponseEntity.ok(fieldOfficerService.deactivateOfficer(id));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<OfficerResponse> activateOfficer(@PathVariable Long id) {
        return ResponseEntity.ok(fieldOfficerService.activateOfficer(id));
    }

    @PatchMapping("/{id}/reset-password")
    public ResponseEntity<OfficerResponse> resetPassword(
            @PathVariable Long id,
            @Valid @RequestBody ResetPasswordRequest request) {

        return ResponseEntity.ok(fieldOfficerService.resetPassword(id, request));
    }
}
