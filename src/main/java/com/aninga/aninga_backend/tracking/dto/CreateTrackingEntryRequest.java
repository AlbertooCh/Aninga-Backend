package com.aninga.aninga_backend.tracking.dto;

import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.tracking.model.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTrackingEntryRequest {
    private int malId;
    private MediaType mediaType;
    private TrackingStatus trackingStatus;
    private int progress = 0;
    private Float userScore;
    private boolean favorite = false;
    private String notes;
}