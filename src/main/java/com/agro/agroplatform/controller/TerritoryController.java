package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.TerritoryRequest;
import com.agro.agroplatform.dto.response.TerritoryResponse;
import com.agro.agroplatform.service.TerritoryService;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TerritoryController {

    private final TerritoryService territoryService;

    @GetMapping("/api/admin/territories")
    public ResponseEntity<List<TerritoryResponse>> getAllTerritories() {
        return ResponseEntity.ok(territoryService.getAllTerritories());
    }

    @GetMapping("/api/admin/territories/{id}")
    public ResponseEntity<TerritoryResponse> getTerritoryById(@PathVariable Long id) {
        return ResponseEntity.ok(territoryService.getTerritoryById(id));
    }

    @PostMapping("/api/admin/territories")
    public ResponseEntity<TerritoryResponse> createTerritory(
            @Valid @RequestBody TerritoryRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(territoryService.createTerritory(request));
    }

    @PutMapping("/api/admin/territories/{id}")
    public ResponseEntity<TerritoryResponse> updateTerritory(
            @PathVariable Long id,
            @Valid @RequestBody TerritoryRequest request) {

        return ResponseEntity.ok(territoryService.updateTerritory(id, request));
    }

    @DeleteMapping("/api/admin/territories/{id}")
    public ResponseEntity<Void> deleteTerritory(@PathVariable Long id) {
        territoryService.deleteTerritory(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/api/admin/territories/{territoryId}/assign-officer/{officerId}")
    public ResponseEntity<TerritoryResponse> assignOfficer(
            @PathVariable Long territoryId,
            @PathVariable Long officerId) {

        return ResponseEntity.ok(territoryService.assignOfficer(territoryId, officerId));
    }

    @PatchMapping("/api/admin/territories/{territoryId}/remove-officer/{officerId}")
    public ResponseEntity<TerritoryResponse> removeOfficer(
            @PathVariable Long territoryId,
            @PathVariable Long officerId) {

        return ResponseEntity.ok(territoryService.removeOfficer(territoryId, officerId));
    }

    @GetMapping("/api/admin/officers/{officerId}/territories")
    public ResponseEntity<List<TerritoryResponse>> getTerritoriesByOfficer(
            @PathVariable Long officerId) {

        return ResponseEntity.ok(territoryService.getTerritoriesByOfficer(officerId));
    }

    @GetMapping("/api/officer/territories/my")
    public ResponseEntity<List<TerritoryResponse>> getMyTerritories(Authentication authentication) {
        return ResponseEntity.ok(territoryService.getMyTerritories(authentication.getName()));
    }
}
