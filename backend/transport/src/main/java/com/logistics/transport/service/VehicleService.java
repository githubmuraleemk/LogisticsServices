package com.logistics.transport.service;

import com.logistics.transport.entity.Driver;
import com.logistics.transport.entity.Vehicle;
import com.logistics.transport.exception.BadRequestException;
import com.logistics.transport.exception.ResourceNotFoundException;
import com.logistics.transport.repository.DriverRepository;
import com.logistics.transport.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepo;
    private final DriverRepository driverRepo;

    public VehicleService(VehicleRepository vehicleRepo, DriverRepository driverRepo) {
        this.vehicleRepo = vehicleRepo;
        this.driverRepo = driverRepo;
    }

    public Vehicle create(Vehicle vehicle, Long driverId) {

        if (vehicleRepo.findByVehicleNumber(vehicle.getVehicleNumber()).isPresent()) {
            throw new BadRequestException("Vehicle number already exists");
        }

        if (driverId != null) {
            Driver driver = driverRepo.findById(driverId)
                    .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
            vehicle.setDriver(driver);
        }

        return vehicleRepo.save(vehicle);
    }

    public List<Vehicle> getAll() {
        return vehicleRepo.findAll();
    }

    public Vehicle getById(Long id) {
        return vehicleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
    }

    public Vehicle update(Long id, Vehicle updated, Long driverId) {

        Vehicle existing = getById(id);

        existing.setVehicleNumber(updated.getVehicleNumber());
        existing.setVehicleType(updated.getVehicleType());
        existing.setCapacity(updated.getCapacity());
        existing.setStatus(updated.getStatus());

        if (driverId != null) {
            Driver driver = driverRepo.findById(driverId)
                    .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
            existing.setDriver(driver);
        }

        return vehicleRepo.save(existing);
    }

    public void delete(Long id) {
        Vehicle vehicle = getById(id);
        vehicleRepo.delete(vehicle);
    }
}
