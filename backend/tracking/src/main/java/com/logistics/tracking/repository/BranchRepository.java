package com.logistics.tracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.tracking.entity.BranchOffice;

public interface BranchRepository extends JpaRepository<BranchOffice, Long> {
}
