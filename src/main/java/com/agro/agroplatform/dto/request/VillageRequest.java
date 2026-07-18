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
public class VillageRequest {

    @NotBlank(message = "Village name is required")
    @Size(max = 100, message = "Village name cannot exceed 100 characters")
    private String name;

    @Size(max = 100, message = "Main crop cannot exceed 100 characters")
    private String mainCrop;

    @Pattern(regexp = "^$|^\\d{6}$", message = "Pincode must be 6 digits")
    private String pincode;

    @NotNull(message = "Territory id is required")
    private Long territoryId;
}
