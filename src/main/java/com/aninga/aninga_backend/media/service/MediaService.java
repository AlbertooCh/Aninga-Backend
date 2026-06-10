package com.aninga.aninga_backend.media.service;

import com.aninga.aninga_backend.media.dto.MediaSnapshotRequest;
import com.aninga.aninga_backend.media.model.Genre;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.model.MediaStatus;
import com.aninga.aninga_backend.media.model.Season;
import com.aninga.aninga_backend.media.repository.GenreRepository;
import com.aninga.aninga_backend.media.repository.MediaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MediaService {
    private MediaRepository mediaRepository;
    private GenreRepository genreRepository;


    public Media findOrCreateMedia(MediaSnapshotRequest request) {
        return mediaRepository
                .findByMalIDAndMediaType(request.getMalId(), request.getMediaType())
                .orElseGet(() -> createMedia(request));
    }
    private Media createMedia(MediaSnapshotRequest request) {
        Media media = new Media();

        media.setMalID(request.getMalId());
        media.setMediaType(request.getMediaType());
        media.setTitle(request.getTitle());
        media.setTitleEnglish(request.getTitleEnglish());
        media.setImageUrl(request.getImageUrl());
        media.setSeason(request.getSeason());
        media.setChapters(request.getChapters());
        media.setStatus(request.getStatus());
        media.setAverageScore(request.getAverageScore());
        media.setSynopsis(request.getSynopsis());
        media.setYear(request.getYear());

        List<Genre> resolvedGenres = resolveGenres(request.getGenres());
        media.setGenres(resolvedGenres);

        return mediaRepository.save(media);
    }

    private List<Genre> resolveGenres(List<Genre> genres) {
        List<Genre> resolvedGenres = new ArrayList<>();

        if (genres == null) {
            return resolvedGenres;
        }

        for (Genre genre : genres) {
            Genre resolvedGenre = genreRepository
                    .findByNameIgnoreCase(genre.getName())
                    .orElseGet(() -> genreRepository.save(genre));

            resolvedGenres.add(resolvedGenre);
        }

        return resolvedGenres;
    }

    public List<Media> getAllMedia() {
        return mediaRepository.findAll();
    }

    public Media getMediaById(int id) {
        return mediaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Media not found"));
    }
}
