package com.aninga.aninga_backend.tracking.service;

import com.aninga.aninga_backend.common.exceptions.DuplicatedTrackingEntryException;
import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.service.MediaService;
import com.aninga.aninga_backend.tracking.dto.CreateTrackingEntryRequest;
import com.aninga.aninga_backend.tracking.dto.TrackingEntryResponse;
import com.aninga.aninga_backend.tracking.dto.UpdateTrackingEntryRequest;
import com.aninga.aninga_backend.tracking.mapper.TrackingMapper;
import com.aninga.aninga_backend.tracking.model.UserMediaEntry;
import com.aninga.aninga_backend.tracking.repository.UserMediaEntryRepository;
import com.aninga.aninga_backend.user.model.User;
import com.aninga.aninga_backend.user.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TrackingService {
    private final TrackingMapper trackingMapper;
    private final UserMediaEntryRepository userMediaEntryRepository;
    private final UserService userService;
    private final MediaService mediaService;
    /*
    methods:
    addToMyList(username, request)
    getMyList(username)
    updateEntry(username, EntryId, request)
    deleteEntry(username, EntryId)
     */
    public TrackingEntryResponse addToMyList(String username, CreateTrackingEntryRequest request){
        User user = userService.findUserByUsernameOrThrow(username);
        Media media = mediaService.findOrCreateMedia(request.getMalId(), request.getMediaType());
        if(userMediaEntryRepository.findByUserAndMedia(user,media).isPresent()){
            throw new DuplicatedTrackingEntryException("You already track this media");
        }
        return trackingMapper.toResponseDTO(create(user, media,request));
    }

    public List<TrackingEntryResponse> getMyList(String username){
        User user = userService.findUserByUsernameOrThrow(username);
        List<UserMediaEntry> userMediaEntries = userMediaEntryRepository.findByUser(user);
        List<TrackingEntryResponse> trackingEntries = new ArrayList<>();
        for (UserMediaEntry userMediaEntry : userMediaEntries) {
            trackingEntries.add(trackingMapper.toResponseDTO(userMediaEntry));
        }
        return  trackingEntries;
    }

    public TrackingEntryResponse updateEntry(String username, Long entryId, UpdateTrackingEntryRequest request){
        User user = userService.findUserByUsernameOrThrow(username);
        UserMediaEntry entry = userMediaEntryRepository.findByIdAndUser(entryId,user)
                .orElseThrow(() -> new EntityNotFoundException("You are not tracking this media"));
        if(request.getFavorite() != null){
            entry.setFavorite(request.getFavorite());
        }
        if(request.getCompletedAt() != null){
            entry.setCompletedAt(request.getCompletedAt());
        }
        if(request.getStartedAt() != null){
            entry.setStartedAt(request.getStartedAt());
        }
        if(request.getTrackingStatus() != null){
            entry.setTrackingStatus(request.getTrackingStatus());
        }
        if(request.getNotes() != null){
            entry.setNotes(request.getNotes());
        }
        if(request.getProgress() != null){
            entry.setProgress(request.getProgress());
        }
        if(request.getUserScore() != null){
            entry.setUserScore(request.getUserScore());
        }
        userMediaEntryRepository.save(entry);
        return trackingMapper.toResponseDTO(entry);
    }

    public void deleteEntry(String username, Long entryId){
        User user = userService.findUserByUsernameOrThrow(username);
        UserMediaEntry entry = userMediaEntryRepository.findByIdAndUser(entryId,user).orElse(null);
        if(entry == null){
            throw new EntityNotFoundException("You are not tracking this media");
        }
        userMediaEntryRepository.delete(entry);
    }


    private UserMediaEntry create(User user, Media media, CreateTrackingEntryRequest request){
        UserMediaEntry userMediaEntry = new UserMediaEntry();
        userMediaEntry.setUser(user);
        userMediaEntry.setMedia(media);
        userMediaEntry.setTrackingStatus(request.getTrackingStatus());
        userMediaEntry.setProgress(request.getProgress());
        userMediaEntry.setUserScore(request.getUserScore());
        userMediaEntry.setFavorite(request.isFavorite());
        userMediaEntry.setNotes(request.getNotes());
        return userMediaEntryRepository.save(userMediaEntry);
    }
}
