package com.logistics.master.repository;

import com.logistics.master.entity.RateCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RateCardRepository extends JpaRepository<RateCard, Long> {

    List<RateCard> findByArticleIdAndFromZoneIdAndToZoneIdAndStatus(
            Long articleId, Long fromZoneId, Long toZoneId, String status);
}
