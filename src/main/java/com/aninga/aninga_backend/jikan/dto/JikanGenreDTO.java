package com.aninga.aninga_backend.jikan.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class JikanGenreDTO {

    @JsonProperty("mal_id")
    private int malId;

    private String type;

    private String name;

    private String url;
}