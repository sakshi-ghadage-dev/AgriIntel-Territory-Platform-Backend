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
public class VillageResponse {

    private Long id;
    private String name;
    private String mainCrop;
    private String pincode;
    private boolean active;
    private Long territoryId;
    private String territoryName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
