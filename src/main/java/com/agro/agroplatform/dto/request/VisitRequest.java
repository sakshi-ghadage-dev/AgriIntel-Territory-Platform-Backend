package com.agro.agroplatform.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitRequest {

    @NotBlank(message = "Contact type is required")
    private String contactType;

    private Long farmerId;

    private Long dealerId;

    @NotNull(message = "Visit date is required")
    private LocalDate visitDate;

    private LocalTime visitTime;

    @NotBlank(message = "Visit type is required")
    @Size(max = 100, message = "Visit type cannot exceed 100 characters")
    private String visitType;

    @NotBlank(message = "Purpose is required")
    @Size(max = 200, message = "Purpose cannot exceed 200 characters")
    private String purpose;

    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;

    @Size(max = 1000, message = "Feedback cannot exceed 1000 characters")
    private String feedback;

    @Size(max = 1000, message = "Demand observation cannot exceed 1000 characters")
    private String demandObservation;

    @Size(max = 1000, message = "Competitor observation cannot exceed 1000 characters")
    private String competitorObservation;

    private boolean followUpRequired;

    private LocalDate followUpDate;

    @Size(max = 1000, message = "Follow-up notes cannot exceed 1000 characters")
    private String followUpNotes;

    @AssertTrue(message = "Farmer id is required for FARMER visits and dealer id is required for DEALER visits")
    public boolean isValidContactTarget() {
        if (contactType == null) {
            return true;
        }

        String normalizedContactType = contactType.trim().toUpperCase();

        if ("FARMER".equals(normalizedContactType)) {
            return farmerId != null && dealerId == null;
        }

        if ("DEALER".equals(normalizedContactType)) {
            return dealerId != null && farmerId == null;
        }

        return false;
    }
}
