package com.logistics.billing.repository;

import com.logistics.billing.entity.WeightSlab;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface WeightSlabRepository extends JpaRepository<WeightSlab, Long> {

    @Query("""
        SELECT w FROM WeightSlab w
        WHERE :weight BETWEEN w.minWeight AND w.maxWeight
    """)    
    Optional<WeightSlab> findByWeight(@Param("weight") Double weight);
}
