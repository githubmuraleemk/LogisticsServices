package com.logistics.master.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.logistics.master.entity.ZoneMaster;

public interface ZoneMasterRepository extends JpaRepository<ZoneMaster, Long> {
}
