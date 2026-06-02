package com.logistics.transport.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.transport.entity.TripParcelMapping;

public interface TripParcelMappingRepository extends JpaRepository<TripParcelMapping, Long> {

    List<TripParcelMapping> findByTripIdAndActiveTrue(String tripId);

    boolean existsByTrackingIdAndActiveTrue(String trackingId);
}