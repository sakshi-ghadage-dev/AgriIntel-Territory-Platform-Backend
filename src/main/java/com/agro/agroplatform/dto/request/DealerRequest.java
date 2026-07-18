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
public class DealerRequest {

    @NotBlank(message = "Owner name is required")
    @Size(max = 100, message = "Owner name cannot exceed 100 characters")
    private String ownerName;

    @NotBlank(message = "Shop name is required")
    @Size(max = 150, message = "Shop name cannot exceed 150 characters")
    private String shopName;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Enter a valid 10-digit mobile number"
    )
    private String phone;

    @Size(max = 300, message = "Address cannot exceed 300 characters")
    private String address;

    @Size(max = 50, message = "Influence level cannot exceed 50 characters")
    private String influenceLevel;

    @Size(max = 50, message = "Market position cannot exceed 50 characters")
    private String marketPosition;

    @Size(max = 500, message = "Products sold cannot exceed 500 characters")
    private String productsSold;

    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;

    @NotNull(message = "Village id is required")
    private Long villageId;
}
