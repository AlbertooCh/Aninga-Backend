package com.aninga.aninga_backend.tracking.dto;

import com.aninga.aninga_backend.media.dto.MediaResponse;
import com.aninga.aninga_backend.tracking.model.TrackingStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TrackingEntryResponse {

    private Long id;
    private String notes;
    private LocalDate startedAt;
    private LocalDate completedAt;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private int progress;
    private TrackingStatus trackingStatus;
    private Float userScore;
    private MediaResponse media;
}
