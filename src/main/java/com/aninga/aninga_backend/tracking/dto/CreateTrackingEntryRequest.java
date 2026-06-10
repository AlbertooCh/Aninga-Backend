package com.aninga.aninga_backend.tracking.dto;

import com.aninga.aninga_backend.media.dto.MediaSnapshotRequest;
import com.aninga.aninga_backend.media.model.Genre;
import com.aninga.aninga_backend.media.model.MediaStatus;
import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.media.model.Season;
import com.aninga.aninga_backend.tracking.model.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CreateTrackingEntryRequest {
    private MediaSnapshotRequest media;
    private TrackingStatus trackingStatus;
    private int progress;
    private Float userScore;
    private boolean favorite;
    private String notes;

}
