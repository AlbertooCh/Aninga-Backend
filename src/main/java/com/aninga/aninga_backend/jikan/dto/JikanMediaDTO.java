package com.aninga.aninga_backend.jikan.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;


@Data
public class JikanMediaDTO {

    @JsonProperty("mal_id")
    private int malId;

    private String title;

    @JsonProperty("title_english")
    private String titleEnglish;

    private JikanImagesDTO images;

    private Integer episodes;

    private Integer chapters;

    private String status;

    private Float score;

    private String synopsis;

    private String season;

    private Integer year;

    private List<JikanGenreDTO> genres;
}