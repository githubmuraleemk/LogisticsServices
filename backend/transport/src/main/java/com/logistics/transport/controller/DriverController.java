package com.logistics.transport.controller;

import com.logistics.transport.dto.DriverDTO;
import com.logistics.transport.entity.Driver;
import com.logistics.transport.service.DriverService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/drivers")
@CrossOrigin
public class DriverController {

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    // 🔹 CREATE
    @PostMapping
    public DriverDTO create(@RequestBody DriverDTO dto) {
        Driver driver = mapToEntity(dto);
        Driver saved = service.create(driver);
        return mapToDTO(saved);
    }

    // 🔹 GET ALL
    @GetMapping
    public List<DriverDTO> getAll() {
        return service.getAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public DriverDTO getById(@PathVariable Long id) {
        return mapToDTO(service.getById(id));
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public DriverDTO update(@PathVariable Long id, @RequestBody DriverDTO dto) {
        Driver driver = mapToEntity(dto);
        Driver updated = service.update(id, driver);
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

    private Driver mapToEntity(DriverDTO dto) {
        Driver driver = new Driver();
        driver.setDriverId(dto.getDriverId());
        driver.setName(dto.getName());
        driver.setMobile(dto.getMobile());
        driver.setLicenseNumber(dto.getLicenseNumber());
        driver.setAddress(dto.getAddress());
        driver.setStatus(dto.getStatus());
        return driver;
    }

    private DriverDTO mapToDTO(Driver driver) {
        DriverDTO dto = new DriverDTO();
        dto.setDriverId(driver.getDriverId());
        dto.setName(driver.getName());
        dto.setMobile(driver.getMobile());
        dto.setLicenseNumber(driver.getLicenseNumber());
        dto.setAddress(driver.getAddress());
        dto.setStatus(driver.getStatus());
        return dto;
    }
}