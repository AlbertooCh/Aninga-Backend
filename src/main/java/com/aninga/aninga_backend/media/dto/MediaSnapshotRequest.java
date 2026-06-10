package com.aninga.aninga_backend.media.dto;

import com.aninga.aninga_backend.media.model.Genre;
import com.aninga.aninga_backend.media.model.MediaStatus;
import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.media.model.Season;
import com.aninga.aninga_backend.tracking.model.TrackingStatus;
import lombok.Data;

import java.util.List;

@Data
public class MediaSnapshotRequest {
    private int malId;
    private MediaType mediaType;
    private String title;
    private String titleEnglish;
    private String imageUrl;
    private int chapters;
    private MediaStatus status;
    private float averageScore;
    private String synopsis;
    private int year;
    private Season season;
    private List<Genre> genres;
}
