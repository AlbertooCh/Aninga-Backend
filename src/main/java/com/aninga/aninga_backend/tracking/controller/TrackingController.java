package com.aninga.aninga_backend.tracking.controller;

import com.aninga.aninga_backend.tracking.dto.CreateTrackingEntryRequest;
import com.aninga.aninga_backend.tracking.dto.TrackingEntryResponse;
import com.aninga.aninga_backend.tracking.dto.UpdateTrackingEntryRequest;
import com.aninga.aninga_backend.tracking.service.TrackingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tracking")
@AllArgsConstructor
public class TrackingController {
    private final TrackingService trackingService;

    @PostMapping("/")
    public ResponseEntity<TrackingEntryResponse> addTracking(@AuthenticationPrincipal Jwt jwt,
                                                             @RequestBody CreateTrackingEntryRequest createTrackingEntryRequest) {
        String username = jwt.getSubject();
        TrackingEntryResponse trackingEntryResponse = trackingService.addToMyList(username, createTrackingEntryRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(trackingEntryResponse);
    }

    @GetMapping("/me")
    public ResponseEntity<List<TrackingEntryResponse>> myTracking(@AuthenticationPrincipal Jwt jwt){
        String username = jwt.getSubject();
        return ResponseEntity.ok(trackingService.getMyList(username));
    }

    @PatchMapping("/{entryId}")
    public ResponseEntity<TrackingEntryResponse> updateTracking(@AuthenticationPrincipal Jwt jwt,
                                                                @PathVariable Long entryId,
                                                                @RequestBody UpdateTrackingEntryRequest updateTrackingEntryRequest) {
        String username = jwt.getSubject();
        return ResponseEntity.ok(trackingService.updateEntry(username, entryId, updateTrackingEntryRequest));
    }

    @DeleteMapping("({entryId}")
    public ResponseEntity<Void> deleteTracking(@AuthenticationPrincipal Jwt jwt,@PathVariable Long entryId) {
        String username = jwt.getSubject();
        trackingService.deleteEntry(username, entryId);
        return ResponseEntity.noContent().build();
    }

}
