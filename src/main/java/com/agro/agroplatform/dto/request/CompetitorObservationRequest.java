package com.agro.agroplatform.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompetitorObservationRequest {

    @NotBlank(message = "Contact type is required")
    private String contactType;

    private Long farmerId;
    private Long dealerId;
    private Long visitId;

    @NotBlank(message = "Competitor name is required")
    @Size(max = 150, message = "Competitor name cannot exceed 150 characters")
    private String competitorName;

    @Size(max = 150, message = "Product name cannot exceed 150 characters")
    private String productName;

    @Size(max = 100, message = "Activity type cannot exceed 100 characters")
    private String activityType;

    @Size(max = 100, message = "Price offer cannot exceed 100 characters")
    private String priceOffer;

    @NotBlank(message = "Observation is required")
    @Size(max = 1000, message = "Observation cannot exceed 1000 characters")
    private String observation;

    @AssertTrue(message = "Farmer id is required for FARMER observation and dealer id is required for DEALER observation")
    public boolean isValidContactTarget() {
        if (contactType == null) return true;
        String type = contactType.trim().toUpperCase();
        if ("FARMER".equals(type)) return farmerId != null && dealerId == null;
        if ("DEALER".equals(type)) return dealerId != null && farmerId == null;
        return false;
    }
}
