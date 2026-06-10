package com.aninga.aninga_backend.tracking.dto;

import com.aninga.aninga_backend.tracking.model.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UpdateTrackingEntryRequest {

    private TrackingStatus trackingStatus;
    private Integer progress;
    private Float userScore;
    private Boolean Favorite;
    private String notes;
    private LocalDate startedAt;
    private LocalDate completedAt;
}
