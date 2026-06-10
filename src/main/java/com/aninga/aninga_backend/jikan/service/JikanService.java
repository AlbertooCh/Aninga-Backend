package com.aninga.aninga_backend.jikan.service;

import com.aninga.aninga_backend.jikan.client.JikanClient;
import com.aninga.aninga_backend.jikan.dto.JikanDetailResponseDTO;
import com.aninga.aninga_backend.jikan.dto.JikanMediaDTO;
import com.aninga.aninga_backend.jikan.dto.JikanSearchResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JikanService {

    private final JikanClient jikanClient;

    public List<JikanMediaDTO> searchAnime(String query) {
        JikanSearchResponseDTO response = jikanClient.searchAnime(query);
        return response.getData();
    }

    public List<JikanMediaDTO> searchManga(String query) {
        JikanSearchResponseDTO response = jikanClient.searchManga(query);
        return response.getData();
    }

    public JikanMediaDTO getAnimeById(int malId) {
        JikanDetailResponseDTO response = jikanClient.getAnimeById(malId);
        return response.getData();
    }

    public JikanMediaDTO getMangaById(int malId) {
        JikanDetailResponseDTO response = jikanClient.getMangaById(malId);
        return response.getData();
    }
}