package com.logistics.tracking.controller;

import com.logistics.tracking.dto.TrackingResponseDTO;
import com.logistics.tracking.service.TrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @GetMapping("/{parcelId}")
    public ResponseEntity<List<TrackingResponseDTO>> getTracking(
            @PathVariable Long parcelId) {

        return ResponseEntity.ok(trackingService.getTrackingByParcelId(parcelId));
    }
    
    @GetMapping("/track/{trackingNumber}")
    public ResponseEntity<List<TrackingResponseDTO>> trackByNumber(
            @PathVariable String trackingNumber) {

        return ResponseEntity.ok(
                trackingService.getTrackingByTrackingNumber(trackingNumber));
    }
}
