package com.agro.agroplatform.controller;

import com.agro.agroplatform.dto.request.VisitRequest;
import com.agro.agroplatform.dto.response.VisitResponse;
import com.agro.agroplatform.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VisitController {

    private final VisitService visitService;

    @GetMapping("/api/admin/visits")
    public ResponseEntity<List<VisitResponse>> getAllVisits() {
        return ResponseEntity.ok(visitService.getAllVisits());
    }

    @GetMapping("/api/admin/visits/{id}")
    public ResponseEntity<VisitResponse> getVisitById(@PathVariable Long id) {
        return ResponseEntity.ok(visitService.getVisitById(id));
    }

    @GetMapping("/api/officer/visits/my")
    public ResponseEntity<List<VisitResponse>> getMyVisits(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            Authentication authentication) {

        if (date != null) {
            return ResponseEntity.ok(visitService.getMyVisitsByDate(authentication.getName(), date));
        }

        return ResponseEntity.ok(visitService.getMyVisits(authentication.getName()));
    }

    @GetMapping("/api/officer/visits/{id}")
    public ResponseEntity<VisitResponse> getMyVisitById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(visitService.getMyVisitById(id, authentication.getName()));
    }

    @PostMapping("/api/officer/visits")
    public ResponseEntity<VisitResponse> createVisit(
            @Valid @RequestBody VisitRequest request,
            Authentication authentication) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(visitService.createVisit(request, authentication.getName()));
    }

    @PutMapping("/api/officer/visits/{id}")
    public ResponseEntity<VisitResponse> updateVisit(
            @PathVariable Long id,
            @Valid @RequestBody VisitRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(visitService.updateVisit(id, request, authentication.getName()));
    }

    @DeleteMapping("/api/officer/visits/{id}")
    public ResponseEntity<Void> deleteVisit(
            @PathVariable Long id,
            Authentication authentication) {

        visitService.deleteVisit(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
