package com.aninga.aninga_backend.jikan.client;

import com.aninga.aninga_backend.jikan.dto.JikanDetailResponseDTO;
import com.aninga.aninga_backend.jikan.dto.JikanSearchResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class JikanClient {

    private static final String BASE_URL = "https://api.jikan.moe/v4";

    private final WebClient.Builder webClientBuilder;

    public JikanSearchResponseDTO searchAnime(String query) {
        return webClientBuilder
                .baseUrl(BASE_URL)
                .build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/anime")
                        .queryParam("q", query)
                        .queryParam("sfw", true)
                        .build()
                )
                .retrieve()
                .bodyToMono(JikanSearchResponseDTO.class)
                .block();
    }

    public JikanSearchResponseDTO searchManga(String query) {
        return webClientBuilder
                .baseUrl(BASE_URL)
                .build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/manga")
                        .queryParam("q", query)
                        .queryParam("sfw", true)
                        .build()
                )
                .retrieve()
                .bodyToMono(JikanSearchResponseDTO.class)
                .block();
    }

    public JikanDetailResponseDTO getAnimeById(int malId) {
        return webClientBuilder
                .baseUrl(BASE_URL)
                .build()
                .get()
                .uri("/anime/{id}", malId)
                .retrieve()
                .bodyToMono(JikanDetailResponseDTO.class)
                .block();
    }

    public JikanDetailResponseDTO getMangaById(int malId) {
        return webClientBuilder
                .baseUrl(BASE_URL)
                .build()
                .get()
                .uri("/manga/{id}", malId)
                .retrieve()
                .bodyToMono(JikanDetailResponseDTO.class)
                .block();
    }
}