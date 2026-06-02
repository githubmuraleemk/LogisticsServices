package com.logistics.billing.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.logistics.billing.entity.RateCard;

public interface RateCardRepository extends JpaRepository<RateCard, Long> {
	@Query("""
		    SELECT r FROM RateCard r
		    WHERE r.articleId = :articleId
		      AND r.fromZoneId = :fromZone
		      AND r.toZoneId = :toZone
		      AND r.slabId = :slabId
		      AND r.status = 'ACTIVE'
		""")
		Optional<RateCard> findRate(Long articleId, Long fromZone, Long toZone, Long slabId);
}
