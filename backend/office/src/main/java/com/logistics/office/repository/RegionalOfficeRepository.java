package com.logistics.office.repository;

import com.logistics.office.entity.RegionalOffice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RegionalOfficeRepository extends JpaRepository<RegionalOffice, Long> {

    Optional<RegionalOffice> findByRegionalCode(String regionalCode);

    boolean existsByRegionalCode(String regionalCode);
}
