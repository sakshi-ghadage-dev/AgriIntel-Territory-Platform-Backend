package com.agro.agroplatform.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TerritoryResponse {

    private Long id;
    private String name;
    private String district;
    private String state;
    private String description;
    private boolean active;
    private int villageCount;
    private List<OfficerResponse> assignedOfficers;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
