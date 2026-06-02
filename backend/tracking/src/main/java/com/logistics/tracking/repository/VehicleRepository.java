package com.logistics.tracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.tracking.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
