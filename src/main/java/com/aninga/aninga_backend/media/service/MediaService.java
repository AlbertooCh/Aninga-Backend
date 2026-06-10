package com.aninga.aninga_backend.media.service;

import com.aninga.aninga_backend.jikan.dto.JikanGenreDTO;
import com.aninga.aninga_backend.jikan.dto.JikanMediaDTO;
import com.aninga.aninga_backend.jikan.service.JikanService;
import com.aninga.aninga_backend.media.dto.MediaSnapshotRequest;
import com.aninga.aninga_backend.media.mapper.MediaMapper;
import com.aninga.aninga_backend.media.model.Genre;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.media.repository.GenreRepository;
import com.aninga.aninga_backend.media.repository.MediaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class MediaService {

    private MediaRepository mediaRepository;
    private GenreRepository genreRepository;
    private JikanService jikanService;
    private MediaMapper mediaMapper;

    public Media findOrCreateMedia(MediaSnapshotRequest request) {
        return mediaRepository
                .findByMalIDAndMediaType(request.getMalId(), request.getMediaType())
                .orElseGet(() -> createMedia(request));
    }

    public Media findOrCreateMedia(int malId, MediaType mediaType) {
        return mediaRepository
                .findByMalIDAndMediaType(malId, mediaType)
                .orElseGet(() -> createMediaFromJikan(malId, mediaType));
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

    private Media createMediaFromJikan(int malId, MediaType mediaType) {
        JikanMediaDTO jikanMediaDTO = fetchMediaFromJikan(malId, mediaType);

        if (jikanMediaDTO == null) {
            throw new EntityNotFoundException("Media not found in Jikan");
        }

        Media media = mediaMapper.toMedia(jikanMediaDTO, mediaType);

        List<Genre> resolvedGenres = resolveJikanGenres(jikanMediaDTO.getGenres());
        media.setGenres(resolvedGenres);

        return mediaRepository.save(media);
    }

    private JikanMediaDTO fetchMediaFromJikan(int malId, MediaType mediaType) {
        if (mediaType == MediaType.ANIME) {
            return jikanService.getAnimeById(malId);
        }

        if (mediaType == MediaType.MANGA) {
            return jikanService.getMangaById(malId);
        }

        throw new IllegalArgumentException("Unsupported media type");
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

    private List<Genre> resolveJikanGenres(List<JikanGenreDTO> jikanGenres) {
        List<Genre> resolvedGenres = new ArrayList<>();

        if (jikanGenres == null) {
            return resolvedGenres;
        }

        for (JikanGenreDTO jikanGenreDTO : jikanGenres) {
            Genre resolvedGenre = genreRepository
                    .findByNameIgnoreCase(jikanGenreDTO.getName())
                    .orElseGet(() -> genreRepository.save(mediaMapper.toGenre(jikanGenreDTO)));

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