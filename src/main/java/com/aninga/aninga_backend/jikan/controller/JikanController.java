package com.aninga.aninga_backend.jikan.controller;

import com.aninga.aninga_backend.jikan.dto.JikanMediaDTO;
import com.aninga.aninga_backend.jikan.service.JikanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jikan")
@RequiredArgsConstructor
public class JikanController {

    private final JikanService jikanService;

    @GetMapping("/anime/search")
    public ResponseEntity<List<JikanMediaDTO>> searchAnime(@RequestParam String q) {
        List<JikanMediaDTO> results = jikanService.searchAnime(q);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/manga/search")
    public ResponseEntity<List<JikanMediaDTO>> searchManga(@RequestParam String q) {
        List<JikanMediaDTO> results = jikanService.searchManga(q);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/anime/{malId}")
    public ResponseEntity<JikanMediaDTO> getAnimeById(@PathVariable int malId) {
        JikanMediaDTO result = jikanService.getAnimeById(malId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/manga/{malId}")
    public ResponseEntity<JikanMediaDTO> getMangaById(@PathVariable int malId) {
        JikanMediaDTO result = jikanService.getMangaById(malId);
        return ResponseEntity.ok(result);
    }
}