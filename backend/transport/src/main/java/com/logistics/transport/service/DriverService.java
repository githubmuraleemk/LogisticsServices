package com.logistics.transport.service;

import com.logistics.transport.entity.Driver;
import com.logistics.transport.exception.ResourceNotFoundException;
import com.logistics.transport.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repo;

    public DriverService(DriverRepository repo) {
        this.repo = repo;
    }

    public Driver create(Driver driver) {
        return repo.save(driver);
    }

    public List<Driver> getAll() {
        return repo.findAll();
    }

    public Driver getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + id));
    }

    public Driver update(Long id, Driver updated) {
        Driver existing = getById(id);

        existing.setName(updated.getName());
        existing.setMobile(updated.getMobile());
        existing.setLicenseNumber(updated.getLicenseNumber());
        existing.setAddress(updated.getAddress());
        existing.setStatus(updated.getStatus());

        return repo.save(existing);
    }

    public void delete(Long id) {
        Driver driver = getById(id);
        repo.delete(driver);
    }
}
