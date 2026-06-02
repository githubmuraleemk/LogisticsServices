package com.logistics.master.service;

import com.logistics.master.entity.WeightSlab;
import com.logistics.master.exception.ResourceNotFoundException;
import com.logistics.master.repository.WeightSlabRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeightSlabService {

    private final WeightSlabRepository repo;

    public WeightSlabService(WeightSlabRepository repo) {
        this.repo = repo;
    }

    public WeightSlab create(WeightSlab slab) {
        return repo.save(slab);
    }

    public List<WeightSlab> getAll() {
        return repo.findAll();
    }

    public WeightSlab getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Slab not found"));
    }

    public WeightSlab update(Long id, WeightSlab slab) {
        WeightSlab existing = getById(id);
        existing.setMinWeight(slab.getMinWeight());
        existing.setMaxWeight(slab.getMaxWeight());
        existing.setDescription(slab.getDescription());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
