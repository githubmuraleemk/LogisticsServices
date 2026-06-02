package com.logistics.master.service;

import com.logistics.master.entity.RateCard;
import com.logistics.master.exception.ResourceNotFoundException;
import com.logistics.master.repository.RateCardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RateCardService {

    private final RateCardRepository repo;    

    public RateCardService(RateCardRepository repo) {
        this.repo = repo;
    }

    public RateCard create(RateCard rc) {
        return repo.save(rc);
    }

    public List<RateCard> getAll() {
        return repo.findAll();
    }

    public RateCard getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RateCard not found"));
    }

    public RateCard update(Long id, RateCard rc) {
        RateCard existing = getById(id);

        existing.setArticleId(rc.getArticleId());
        existing.setFromZoneId(rc.getFromZoneId());
        existing.setToZoneId(rc.getToZoneId());
        existing.setSlabId(rc.getSlabId());
        existing.setBasePrice(rc.getBasePrice());
        existing.setPerKgPrice(rc.getPerKgPrice());
        existing.setEffectiveFrom(rc.getEffectiveFrom());
        existing.setEffectiveTo(rc.getEffectiveTo());
        existing.setStatus(rc.getStatus());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
