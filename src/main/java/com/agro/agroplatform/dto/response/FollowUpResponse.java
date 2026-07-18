package com.agro.agroplatform.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FollowUpResponse {

    private Long id;
    private String contactType;
    private Long farmerId;
    private String farmerName;
    private Long dealerId;
    private String dealerName;
    private String dealerShopName;
    private Long visitId;
    private Long villageId;
    private String villageName;
    private Long territoryId;
    private String territoryName;
    private Long assignedToId;
    private String assignedToName;
    private LocalDate dueDate;
    private String reason;
    private String priority;
    private String status;
    private String completionNotes;
    private LocalDateTime completedAt;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
