package com.aninga.aninga_backend.tracking.mapper;

import com.aninga.aninga_backend.tracking.dto.TrackingEntryResponse;
import com.aninga.aninga_backend.tracking.model.UserMediaEntry;
import org.springframework.stereotype.Component;
import com.aninga.aninga_backend.media.mapper.MediaMapper;

@Component
public class TrackingMapper {
    private final MediaMapper mediaMapper;

    public TrackingMapper(MediaMapper mediaMapper) {
        this.mediaMapper = mediaMapper;
    }

    public TrackingEntryResponse toResponseDTO(UserMediaEntry userMediaEntry){
        TrackingEntryResponse response = new TrackingEntryResponse();
        response.setId(userMediaEntry.getId());
        response.setNotes(userMediaEntry.getNotes());
        response.setStartedAt(userMediaEntry.getStartedAt());
        response.setCompletedAt(userMediaEntry.getCompletedAt());
        response.setCreatedAt(userMediaEntry.getCreatedAt());
        response.setUpdatedAt(userMediaEntry.getUpdatedAt());
        response.setProgress(userMediaEntry.getProgress());
        response.setTrackingStatus(userMediaEntry.getTrackingStatus());
        response.setUserScore(userMediaEntry.getUserScore());
        response.setMedia(mediaMapper.toMediaResponse(userMediaEntry.getMedia()));
        return response;
    }
}
