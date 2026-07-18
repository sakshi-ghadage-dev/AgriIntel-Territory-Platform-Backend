package com.agro.agroplatform.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitResponse {

    private Long id;
    private String contactType;
    private Long farmerId;
    private String farmerName;
    private Long dealerId;
    private String dealerName;
    private String dealerShopName;
    private Long villageId;
    private String villageName;
    private Long territoryId;
    private String territoryName;
    private Long visitedById;
    private String visitedByName;
    private LocalDate visitDate;
    private LocalTime visitTime;
    private String visitType;
    private String purpose;
    private String notes;
    private String feedback;
    private String demandObservation;
    private String competitorObservation;
    private boolean followUpRequired;
    private LocalDate followUpDate;
    private String followUpNotes;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
