package com.logistics.tracking.service;

import com.logistics.tracking.dto.TrackingResponseDTO;

import java.util.List;

public interface TrackingService {
    List<TrackingResponseDTO> getTrackingByParcelId(Long parcelId);
    List<TrackingResponseDTO> getTrackingByTrackingNumber(String trackingNumber);
}
