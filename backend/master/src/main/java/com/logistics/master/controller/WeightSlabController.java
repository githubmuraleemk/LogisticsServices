package com.logistics.master.controller;

import com.logistics.master.dto.WeightSlabDTO;
import com.logistics.master.entity.WeightSlab;
import com.logistics.master.service.WeightSlabService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/master/weight-slabs")
@CrossOrigin
public class WeightSlabController {

    private final WeightSlabService service;

    public WeightSlabController(WeightSlabService service) {
        this.service = service;
    }

    @PostMapping
    public WeightSlabDTO create(@RequestBody WeightSlabDTO dto) {
        WeightSlab saved = service.create(mapToEntity(dto));
        return mapToDTO(saved);
    }

    @GetMapping
    public List<WeightSlabDTO> getAll() {
        return service.getAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    
 // 🔹 GET BY ID
    @GetMapping("/{id}")
    public WeightSlabDTO getById(@PathVariable Long id) {
        return mapToDTO(service.getById(id));
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public WeightSlabDTO update(@PathVariable Long id, @RequestBody WeightSlabDTO dto) {
        WeightSlab updated = service.update(id, mapToEntity(dto));
        return mapToDTO(updated);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    private WeightSlab mapToEntity(WeightSlabDTO dto) {
        WeightSlab s = new WeightSlab();
        s.setSlabId(dto.getSlabId());
        s.setMinWeight(dto.getMinWeight());
        s.setMaxWeight(dto.getMaxWeight());
        s.setDescription(dto.getDescription());
        return s;
    }

    private WeightSlabDTO mapToDTO(WeightSlab s) {
        WeightSlabDTO dto = new WeightSlabDTO();
        dto.setSlabId(s.getSlabId());
        dto.setMinWeight(s.getMinWeight());
        dto.setMaxWeight(s.getMaxWeight());
        dto.setDescription(s.getDescription());
        return dto;
    }
}