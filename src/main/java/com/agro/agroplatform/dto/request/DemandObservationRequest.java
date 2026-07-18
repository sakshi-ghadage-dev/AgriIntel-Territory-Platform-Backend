package com.agro.agroplatform.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DemandObservationRequest {

    @NotBlank(message = "Contact type is required")
    private String contactType;

    private Long farmerId;
    private Long dealerId;
    private Long visitId;

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name cannot exceed 150 characters")
    private String productName;

    @Size(max = 100, message = "Category cannot exceed 100 characters")
    private String category;

    @Size(max = 100, message = "Estimated quantity cannot exceed 100 characters")
    private String estimatedQuantity;

    @Size(max = 30, message = "Urgency cannot exceed 30 characters")
    private String urgency;

    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;

    @AssertTrue(message = "Farmer id is required for FARMER demand and dealer id is required for DEALER demand")
    public boolean isValidContactTarget() {
        if (contactType == null) return true;
        String type = contactType.trim().toUpperCase();
        if ("FARMER".equals(type)) return farmerId != null && dealerId == null;
        if ("DEALER".equals(type)) return dealerId != null && farmerId == null;
        return false;
    }
}
