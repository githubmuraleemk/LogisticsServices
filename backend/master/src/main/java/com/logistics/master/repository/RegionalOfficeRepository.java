package com.logistics.master.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.master.entity.RegionalOffice;

public interface RegionalOfficeRepository
        extends JpaRepository<RegionalOffice, Long> {}
