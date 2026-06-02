package com.logistics.tracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.tracking.entity.RegionalOffice;

public interface RegionalRepository extends JpaRepository<RegionalOffice, Long> {
}