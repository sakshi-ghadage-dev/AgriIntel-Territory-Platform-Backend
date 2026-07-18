package com.agro.agroplatform.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackRequest {

    @NotBlank(message = "Contact type is required")
    private String contactType;

    private Long farmerId;
    private Long dealerId;
    private Long visitId;

    @NotBlank(message = "Feedback type is required")
    @Size(max = 100, message = "Feedback type cannot exceed 100 characters")
    private String feedbackType;

    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer rating;

    @NotBlank(message = "Comments are required")
    @Size(max = 1000, message = "Comments cannot exceed 1000 characters")
    private String comments;

    @AssertTrue(message = "Farmer id is required for FARMER feedback and dealer id is required for DEALER feedback")
    public boolean isValidContactTarget() {
        if (contactType == null) return true;
        String type = contactType.trim().toUpperCase();
        if ("FARMER".equals(type)) return farmerId != null && dealerId == null;
        if ("DEALER".equals(type)) return dealerId != null && farmerId == null;
        return false;
    }
}
