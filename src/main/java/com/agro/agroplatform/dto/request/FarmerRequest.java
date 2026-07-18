package com.agro.agroplatform.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerRequest {

    @NotBlank(message = "Farmer name is required")
    @Size(max = 100, message = "Farmer name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Enter a valid 10-digit mobile number"
    )
    private String phone;

    @Size(max = 50, message = "Land size cannot exceed 50 characters")
    private String landSize;

    @Size(max = 100, message = "Main crop cannot exceed 100 characters")
    private String mainCrop;

    @Size(max = 100, message = "Irrigation type cannot exceed 100 characters")
    private String irrigationType;

    @Size(max = 100, message = "Soil type cannot exceed 100 characters")
    private String soilType;

    @Size(max = 100, message = "Farming type cannot exceed 100 characters")
    private String farmingType;

    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;

    @NotNull(message = "Village id is required")
    private Long villageId;
}
