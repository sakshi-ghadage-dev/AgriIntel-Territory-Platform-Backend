package com.agro.agroplatform.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerResponse {

    private Long id;
    private String name;
    private String phone;
    private String landSize;
    private String mainCrop;
    private String irrigationType;
    private String soilType;
    private String farmingType;
    private String notes;
    private boolean active;
    private Long villageId;
    private String villageName;
    private Long territoryId;
    private String territoryName;
    private Long createdById;
    private String createdByName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
