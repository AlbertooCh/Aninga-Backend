package com.aninga.aninga_backend.media.mapper;

import com.aninga.aninga_backend.media.dto.GenreResponse;
import com.aninga.aninga_backend.media.dto.MediaResponse;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.model.Genre;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MediaMapper {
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
        response.setSynopsis(media.getSynopsis());
        response.setAverageScore(media.getAverageScore());
        response.setYear(media.getYear());
        response.setSeason(media.getSeason());
        response.setCreatedAt(media.getCreatedAt());
        response.setUpdatedAt(media.getUpdatedAt());
        response.setGenres(toGenreResponseList(media.getGenres()));
        return response;
    }

    private List<GenreResponse> toGenreResponseList(List<Genre> genres) {
        List<GenreResponse> genresResponse = new ArrayList<>();

        if (genres != null) {
            for (Genre genre : genres) {
                GenreResponse response = new GenreResponse();
                response.setId(genre.getId());
                response.setName(genre.getName());
                genresResponse.add(response);
            }
        }
        return genresResponse;
    }
}
