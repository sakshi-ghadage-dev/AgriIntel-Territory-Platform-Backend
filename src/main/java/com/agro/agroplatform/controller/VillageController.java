package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.VillageRequest;
import com.agro.agroplatform.dto.response.VillageResponse;
import com.agro.agroplatform.service.VillageService;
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
public class VillageController {

    private final VillageService villageService;

    @GetMapping("/api/admin/villages")
    public ResponseEntity<List<VillageResponse>> getAllVillages() {
        return ResponseEntity.ok(villageService.getAllVillages());
    }

    @GetMapping("/api/admin/villages/{id}")
    public ResponseEntity<VillageResponse> getVillageById(@PathVariable Long id) {
        return ResponseEntity.ok(villageService.getVillageById(id));
    }

    @GetMapping("/api/admin/territories/{territoryId}/villages")
    public ResponseEntity<List<VillageResponse>> getVillagesByTerritory(
            @PathVariable Long territoryId) {

        return ResponseEntity.ok(villageService.getVillagesByTerritory(territoryId));
    }

    @PostMapping("/api/admin/villages")
    public ResponseEntity<VillageResponse> createVillage(
            @Valid @RequestBody VillageRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(villageService.createVillage(request));
    }

    @PutMapping("/api/admin/villages/{id}")
    public ResponseEntity<VillageResponse> updateVillage(
            @PathVariable Long id,
            @Valid @RequestBody VillageRequest request) {

        return ResponseEntity.ok(villageService.updateVillage(id, request));
    }

    @DeleteMapping("/api/admin/villages/{id}")
    public ResponseEntity<Void> deleteVillage(@PathVariable Long id) {
        villageService.deleteVillage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/officer/villages/my")
    public ResponseEntity<List<VillageResponse>> getMyVillages(Authentication authentication) {
        return ResponseEntity.ok(villageService.getMyVillages(authentication.getName()));
    }
}
