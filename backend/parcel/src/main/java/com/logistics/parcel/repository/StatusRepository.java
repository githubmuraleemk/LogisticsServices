package com.logistics.parcel.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.parcel.entity.StatusMaster;

public interface StatusRepository extends JpaRepository<StatusMaster, Long> {
	Optional<StatusMaster> findByStatusCode(String statusCode);
}
