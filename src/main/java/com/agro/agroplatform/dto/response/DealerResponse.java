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
public class DealerResponse {

    private Long id;
    private String ownerName;
    private String shopName;
    private String phone;
    private String address;
    private String influenceLevel;
    private String marketPosition;
    private String productsSold;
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
