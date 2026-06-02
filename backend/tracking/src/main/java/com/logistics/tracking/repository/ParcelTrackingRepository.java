package com.logistics.tracking.repository;

import com.logistics.tracking.entity.ParcelTracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParcelTrackingRepository extends JpaRepository<ParcelTracking, Long> {
    List<ParcelTracking> findByParcelIdOrderByEventTimeAsc(Long parcelId);
}
