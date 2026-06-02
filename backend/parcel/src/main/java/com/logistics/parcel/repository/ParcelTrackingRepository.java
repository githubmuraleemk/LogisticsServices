package com.logistics.parcel.repository;

import com.logistics.parcel.entity.ParcelTracking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParcelTrackingRepository extends JpaRepository<ParcelTracking, Long> {
}
