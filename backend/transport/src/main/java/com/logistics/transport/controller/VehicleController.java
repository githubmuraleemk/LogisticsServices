package com.logistics.transport.controller;

import com.logistics.transport.dto.VehicleDTO;
import com.logistics.transport.entity.Vehicle;
import com.logistics.transport.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/vehicles")
@CrossOrigin
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    // 🔹 CREATE
    @PostMapping
    public VehicleDTO create(@RequestBody VehicleDTO dto) {
        Vehicle vehicle = mapToEntity(dto);
        Vehicle saved = service.create(vehicle, dto.getDriverId());
        return mapToDTO(saved);
    }

    // 🔹 GET ALL
    @GetMapping
    public List<VehicleDTO> getAll() {
        return service.getAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public VehicleDTO getById(@PathVariable Long id) {
        return mapToDTO(service.getById(id));
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public VehicleDTO update(@PathVariable Long id, @RequestBody VehicleDTO dto) {
        Vehicle vehicle = mapToEntity(dto);
        Vehicle updated = service.update(id, vehicle, dto.getDriverId());
        return mapToDTO(updated);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ======================
    // 🔹 MAPPING METHODS
    // ======================

    private Vehicle mapToEntity(VehicleDTO dto) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(dto.getVehicleId());
        vehicle.setVehicleNumber(dto.getVehicleNumber());
        vehicle.setVehicleType(dto.getVehicleType());
        vehicle.setCapacity(dto.getCapacity());
        vehicle.setStatus(dto.getStatus());
        return vehicle;
    }

    private VehicleDTO mapToDTO(Vehicle vehicle) {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleId(vehicle.getVehicleId());
        dto.setVehicleNumber(vehicle.getVehicleNumber());
        dto.setVehicleType(vehicle.getVehicleType());
        dto.setCapacity(vehicle.getCapacity());
        dto.setStatus(vehicle.getStatus());

        if (vehicle.getDriver() != null) {
        	
            dto.setDriverId(vehicle.getDriver().getDriverId());
            dto.setDriverName(vehicle.getDriver().getName());
            dto.setDriverMobile(vehicle.getDriver().getMobile());
                    
        }

        return dto;
    }
}