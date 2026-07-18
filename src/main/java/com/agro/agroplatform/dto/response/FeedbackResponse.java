package com.agro.agroplatform.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackResponse {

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
    private Long recordedById;
    private String recordedByName;
    private String feedbackType;
    private Integer rating;
    private String comments;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
