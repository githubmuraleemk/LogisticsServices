package com.logistics.tracking.repository;

import com.logistics.tracking.entity.StatusMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<StatusMaster, Integer> {
}
