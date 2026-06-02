package com.logistics.master.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.logistics.master.dto.ZoneMasterDTO;
import com.logistics.master.entity.ZoneMaster;
import com.logistics.master.exception.ZoneMasterNotFoundException;
import com.logistics.master.repository.ZoneMasterRepository;

@Service
public class ZoneMasterService {

    private final ZoneMasterRepository repository;

    public ZoneMasterService(ZoneMasterRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public ZoneMasterDTO create(ZoneMasterDTO dto) {
        ZoneMaster entity = mapToEntity(dto);
        return mapToDTO(repository.save(entity));
    }

    // GET ALL
    public List<ZoneMasterDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public ZoneMasterDTO getById(Long id) {
        ZoneMaster entity = repository.findById(id)
                .orElseThrow(() -> new ZoneMasterNotFoundException("Zone not found with ID: " + id));
        return mapToDTO(entity);
    }

    // UPDATE
    public ZoneMasterDTO update(Long id, ZoneMasterDTO dto) {
        ZoneMaster entity = repository.findById(id)
                .orElseThrow(() -> new ZoneMasterNotFoundException("Zone not found with ID: " + id));

        
        entity.setZoneName(dto.getZoneName());
        entity.setDescription(dto.getDescription());
        

        return mapToDTO(repository.save(entity));
    }

    // DELETE
    public void delete(Long id) {
        ZoneMaster entity = repository.findById(id)
                .orElseThrow(() -> new ZoneMasterNotFoundException("Zone not found with ID: " + id));

        repository.delete(entity);
    }

    // 🔁 MAPPING METHODS

    private ZoneMasterDTO mapToDTO(ZoneMaster entity) {
        ZoneMasterDTO dto = new ZoneMasterDTO();
        dto.setZoneId(entity.getZoneId());
        
        dto.setZoneName(entity.getZoneName());
        dto.setDescription(entity.getDescription());
        
        return dto;
    }

    private ZoneMaster mapToEntity(ZoneMasterDTO dto) {
        ZoneMaster entity = new ZoneMaster();
        entity.setZoneId(dto.getZoneId());
        
        entity.setZoneName(dto.getZoneName());
        entity.setDescription(dto.getDescription());
        
        return entity;
    }
}
