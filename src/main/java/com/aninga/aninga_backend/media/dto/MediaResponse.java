package com.aninga.aninga_backend.media.dto;

import com.aninga.aninga_backend.media.model.MediaStatus;
import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.media.model.Season;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class MediaResponse {

    private Long id;
    private int malId;
    private MediaType mediaType;
    private String title;
    private String titleEnglish;
    private String imageUrl;
    private int chapters;
    private MediaStatus mediaStatus;
    private float averageScore;
    private String synopsis;
    private int year;
    private Season season;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private List<GenreResponse> genres;
}
