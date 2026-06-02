package com.logistics.master.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.logistics.master.dto.request.StatusRequestDTO;
import com.logistics.master.dto.response.StatusResponseDTO;
import com.logistics.master.entity.StatusMaster;
import com.logistics.master.exception.ResourceNotFoundException;
import com.logistics.master.mapper.StatusMapper;
import com.logistics.master.repository.StatusRepository;
import com.logistics.master.service.StatusService;

@Service
public class StatusServiceImpl implements StatusService {

    private final StatusRepository repo;

    public StatusServiceImpl(StatusRepository repo) {
        this.repo = repo;
    }

    @Override
    public StatusResponseDTO create(StatusRequestDTO dto) {
        StatusMaster entity = StatusMapper.toEntity(dto);
        return StatusMapper.toDTO(repo.save(entity));
    }

    @Override
    public StatusResponseDTO getById(Long id) {
        StatusMaster entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Status not found"));
        return StatusMapper.toDTO(entity);
    }

    @Override
    public List<StatusResponseDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(StatusMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StatusResponseDTO update(Long id, StatusRequestDTO dto) {
        StatusMaster entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Status not found"));

        entity.setStatusCode(dto.getStatusCode());
        entity.setStatusDescription(dto.getStatusDescription());
        entity.setStatusType(dto.getStatusType());
        entity.setSequenceOrder(dto.getSequenceOrder());
        entity.setActive(dto.getActive());

        return StatusMapper.toDTO(repo.save(entity));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<StatusResponseDTO> getActiveByType(String statusType) {
        return repo.findAll().stream()
                .filter(s -> Boolean.TRUE.equals(s.getActive()))
                .filter(s -> statusType.equalsIgnoreCase(s.getStatusType()))
                .map(StatusMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public StatusResponseDTO getByCode(String statusCode) {

        StatusMaster entity = repo.findByStatusCode(statusCode)
            .orElseThrow(() ->
                new ResourceNotFoundException("Status not found: " + statusCode));

        StatusResponseDTO dto = new StatusResponseDTO();
        dto.setStatusId(entity.getStatusId());
        dto.setStatusCode(entity.getStatusCode());
        dto.setStatusDescription(entity.getStatusDescription());

        return dto;
    }
}
