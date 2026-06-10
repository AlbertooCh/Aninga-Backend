package com.aninga.aninga_backend.media.mapper;

import com.aninga.aninga_backend.jikan.dto.JikanGenreDTO;
import com.aninga.aninga_backend.jikan.dto.JikanImageFormatDTO;
import com.aninga.aninga_backend.jikan.dto.JikanImagesDTO;
import com.aninga.aninga_backend.jikan.dto.JikanMediaDTO;
import com.aninga.aninga_backend.media.dto.GenreResponse;
import com.aninga.aninga_backend.media.dto.MediaResponse;
import com.aninga.aninga_backend.media.model.Genre;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.model.MediaStatus;
import com.aninga.aninga_backend.media.model.MediaType;
import com.aninga.aninga_backend.media.model.Season;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MediaMapper {

    public Media toMedia(JikanMediaDTO jikanMediaDTO, MediaType mediaType) {
        Media media = new Media();

        media.setMalID(jikanMediaDTO.getMalId());
        media.setMediaType(mediaType);
        media.setTitle(jikanMediaDTO.getTitle());
        media.setTitleEnglish(jikanMediaDTO.getTitleEnglish());
        media.setImageUrl(extractImageUrl(jikanMediaDTO));
        media.setChapters(resolveChapters(jikanMediaDTO, mediaType));
        media.setStatus(resolveStatus(jikanMediaDTO.getStatus()));
        media.setAverageScore(jikanMediaDTO.getScore() != null ? jikanMediaDTO.getScore() : 0f);
        media.setSynopsis(jikanMediaDTO.getSynopsis());
        media.setYear(jikanMediaDTO.getYear() != null ? jikanMediaDTO.getYear() : 0);
        media.setSeason(resolveSeason(jikanMediaDTO.getSeason()));

        return media;
    }

    public Genre toGenre(JikanGenreDTO jikanGenreDTO) {
        Genre genre = new Genre();
        genre.setName(jikanGenreDTO.getName());
        return genre;
    }

    public MediaResponse toMediaResponse(Media media) {
        MediaResponse response = new MediaResponse();

        response.setId(media.getId());
        response.setMalId(media.getMalID());
        response.setMediaType(media.getMediaType());
        response.setTitle(media.getTitle());
        response.setTitleEnglish(media.getTitleEnglish());
        response.setImageUrl(media.getImageUrl());
        response.setChapters(media.getChapters());
        response.setMediaStatus(media.getStatus());
        response.setAverageScore(media.getAverageScore());
        response.setSynopsis(media.getSynopsis());
        response.setYear(media.getYear());
        response.setSeason(media.getSeason());

        if (media.getGenres() != null) {
            List<GenreResponse> genres = media.getGenres()
                    .stream()
                    .map(this::toGenreResponse)
                    .toList();

            response.setGenres(genres);
        }

        return response;
    }

    public GenreResponse toGenreResponse(Genre genre) {
        GenreResponse response = new GenreResponse();

        response.setId(genre.getId());
        response.setName(genre.getName());

        return response;
    }

    private String extractImageUrl(JikanMediaDTO jikanMediaDTO) {
        JikanImagesDTO images = jikanMediaDTO.getImages();

        if (images == null || images.getJpg() == null) {
            return null;
        }

        JikanImageFormatDTO jpg = images.getJpg();

        if (jpg.getLargeImageUrl() != null) {
            return jpg.getLargeImageUrl();
        }

        return jpg.getImageUrl();
    }

    private int resolveChapters(JikanMediaDTO jikanMediaDTO, MediaType mediaType) {
        if (mediaType == MediaType.ANIME) {
            return jikanMediaDTO.getEpisodes() != null ? jikanMediaDTO.getEpisodes() : 0;
        }

        return jikanMediaDTO.getChapters() != null ? jikanMediaDTO.getChapters() : 0;
    }

    private MediaStatus resolveStatus(String status) {
        if (status == null) {
            return MediaStatus.UNKNOWN;
        }

        String normalizedStatus = status
                .trim()
                .toUpperCase()
                .replace(" ", "_")
                .replace("-", "_");

        try {
            return MediaStatus.valueOf(normalizedStatus);
        } catch (IllegalArgumentException ex) {
            return MediaStatus.UNKNOWN;
        }
    }

    private Season resolveSeason(String season) {
        if (season == null) {
            return null;
        }

        try {
            return Season.valueOf(season.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}