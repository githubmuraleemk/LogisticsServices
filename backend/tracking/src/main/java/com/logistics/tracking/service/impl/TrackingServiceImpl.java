package com.logistics.tracking.service.impl;

import com.logistics.tracking.dto.TrackingResponseDTO;
import com.logistics.tracking.entity.Parcel;
import com.logistics.tracking.entity.ParcelTracking;
import com.logistics.tracking.entity.StatusMaster;
import com.logistics.tracking.repository.*;
import com.logistics.tracking.service.TrackingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrackingServiceImpl implements TrackingService {

    private final ParcelTrackingRepository parcelTrackingRepository;
    private final StatusRepository statusRepository;
    private final BranchRepository branchRepository;
    private final RegionalRepository regionalRepository;
    private final VehicleRepository vehicleRepository;
    private final ParcelRepository parcelRepository; // ✅ NEW

    public TrackingServiceImpl(ParcelTrackingRepository parcelTrackingRepository,
                               StatusRepository statusRepository,
                               BranchRepository branchRepository,
                               RegionalRepository regionalRepository,
                               VehicleRepository vehicleRepository,
                               ParcelRepository parcelRepository) {

        this.parcelTrackingRepository = parcelTrackingRepository;
        this.statusRepository = statusRepository;
        this.branchRepository = branchRepository;
        this.regionalRepository = regionalRepository;
        this.vehicleRepository = vehicleRepository;
        this.parcelRepository = parcelRepository;
    }

    // ===================== EXISTING METHOD =====================
    @Override
    public List<TrackingResponseDTO> getTrackingByParcelId(Long parcelId) {

        List<ParcelTracking> trackingList =
                parcelTrackingRepository.findByParcelIdOrderByEventTimeAsc(parcelId);

        List<TrackingResponseDTO> responseList = new ArrayList<>();

        for (ParcelTracking tracking : trackingList) {

            TrackingResponseDTO dto = new TrackingResponseDTO();

            // ✅ STATUS RESOLUTION
            String statusName = "UNKNOWN";
            if (tracking.getStatusId() != null) {
                StatusMaster status = statusRepository
                        .findById(tracking.getStatusId())
                        .orElse(null);

                if (status != null) {
                    statusName = status.getStatusCode();
                }
            }
            dto.setStatus(statusName);
            
         // ✅ Friendly message for delivered
            if ("DELIVERED".equalsIgnoreCase(statusName)) {
                dto.setLocation("Customer Address");
                dto.setRemarks("Parcel Delivered Successfully");
            } else {
                dto.setRemarks(tracking.getRemarks());
            }

            // ✅ LOCATION RESOLUTION (Helper Method)
            String locationName = resolveLocation(tracking);
            dto.setLocation(locationName);

            dto.setEventTime(tracking.getEventTime());
            dto.setRemarks(tracking.getRemarks());

            responseList.add(dto);
        }

        return responseList;
    }

    // ===================== NEW METHOD (STEP 6) =====================
    @Override
    public List<TrackingResponseDTO> getTrackingByTrackingNumber(String trackingNumber) {

        Parcel parcel = parcelRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));

        return getTrackingByParcelId(parcel.getParcelId());
    }

    // ===================== HELPER METHOD (STEP 5) =====================
    private String resolveLocation(ParcelTracking tracking) {
    	
    	// ✅ HANDLE NULL FIRST
        if (tracking.getLocationId() == null) {
            return "Delivered to customer";
        }

        if ("BRANCH".equalsIgnoreCase(tracking.getLocationType())) {
            return branchRepository.findById(tracking.getLocationId())
                    .map(b -> b.getBranchName())
                    .orElse("Unknown Branch");
        }

        if ("REGIONAL".equalsIgnoreCase(tracking.getLocationType())) {
            return regionalRepository.findById(tracking.getLocationId())
                    .map(r -> r.getRegionalName())
                    .orElse("Unknown Regional");
        }

        if ("VEHICLE".equalsIgnoreCase(tracking.getLocationType())) {
            return vehicleRepository.findById(tracking.getLocationId())
                    .map(v -> v.getVehicleNumber())
                    .orElse("Unknown Vehicle");
        }

        return "Unknown Location";
    }
}