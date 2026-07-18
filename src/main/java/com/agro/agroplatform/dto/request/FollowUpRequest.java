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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FollowUpRequest {

    @NotBlank(message = "Contact type is required")
    private String contactType;

    private Long farmerId;

    private Long dealerId;

    private Long visitId;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @NotBlank(message = "Reason is required")
    @Size(max = 500, message = "Reason cannot exceed 500 characters")
    private String reason;

    @NotBlank(message = "Priority is required")
    @Size(max = 30, message = "Priority cannot exceed 30 characters")
    private String priority;

    @AssertTrue(message = "Farmer id is required for FARMER follow-ups and dealer id is required for DEALER follow-ups")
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
