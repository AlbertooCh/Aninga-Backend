package com.aninga.aninga_backend.media.controller;

import com.aninga.aninga_backend.media.dto.MediaResponse;
import com.aninga.aninga_backend.media.mapper.MediaMapper;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.service.MediaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/media")
@AllArgsConstructor
public class MediaController {

    private final MediaService mediaService;
    private final MediaMapper mediaMapper;

    @GetMapping
    public ResponseEntity<List<MediaResponse>> getAllMedia() {
        List<MediaResponse> response = mediaService.getAllMedia()
                .stream()
                .map(mediaMapper::toMediaResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MediaResponse> getMediaById(@PathVariable int id) {
        Media media = mediaService.getMediaById(id);
        MediaResponse response = mediaMapper.toMediaResponse(media);

        return ResponseEntity.ok(response);
    }
}