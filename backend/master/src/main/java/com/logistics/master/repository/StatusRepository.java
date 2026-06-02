package com.logistics.master.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.logistics.master.entity.StatusMaster;

public interface StatusRepository extends JpaRepository<StatusMaster, Long> {
	Optional<StatusMaster> findByStatusCode(String statusCode);
	//Optional<StatusMaster> findById(Long statusId);
}
