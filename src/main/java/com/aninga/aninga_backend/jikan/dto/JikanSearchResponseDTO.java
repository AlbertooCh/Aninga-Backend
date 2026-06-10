package com.aninga.aninga_backend.jikan.dto;

import lombok.Data;

import java.util.List;

@Data
public class JikanSearchResponseDTO {
    private List<JikanMediaDTO> data;
}