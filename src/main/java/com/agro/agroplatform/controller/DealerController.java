package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.DealerRequest;
import com.agro.agroplatform.dto.response.DealerResponse;
import com.agro.agroplatform.service.DealerService;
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
public class DealerController {

    private final DealerService dealerService;

    @GetMapping("/api/admin/dealers")
    public ResponseEntity<List<DealerResponse>> getAllDealers() {
        return ResponseEntity.ok(dealerService.getAllDealers());
    }

    @GetMapping("/api/admin/dealers/{id}")
    public ResponseEntity<DealerResponse> getDealerById(@PathVariable Long id) {
        return ResponseEntity.ok(dealerService.getDealerById(id));
    }

    @GetMapping("/api/officer/dealers/my")
    public ResponseEntity<List<DealerResponse>> getMyDealers(Authentication authentication) {
        return ResponseEntity.ok(dealerService.getMyDealers(authentication.getName()));
    }

    @GetMapping("/api/officer/dealers/{id}")
    public ResponseEntity<DealerResponse> getMyDealerById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(dealerService.getMyDealerById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/dealers")
    public ResponseEntity<DealerResponse> createDealer(
            @Valid @RequestBody DealerRequest request,
            Authentication authentication) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dealerService.createDealer(request, authentication.getName()));
    }

    @PutMapping("/api/officer/dealers/{id}")
    public ResponseEntity<DealerResponse> updateDealer(
            @PathVariable Long id,
            @Valid @RequestBody DealerRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(dealerService.updateDealer(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/dealers/{id}")
    public ResponseEntity<Void> deleteDealer(
            @PathVariable Long id,
            Authentication authentication) {

        dealerService.deleteDealer(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
