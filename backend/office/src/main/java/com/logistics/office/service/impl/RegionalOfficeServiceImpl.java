package com.logistics.office.service.impl;

import com.logistics.office.dto.request.RegionalOfficeRequest;
import com.logistics.office.dto.response.RegionalOfficeResponse;
import com.logistics.office.entity.RegionalOffice;
import com.logistics.office.exception.ResourceAlreadyExistsException;
import com.logistics.office.exception.ResourceNotFoundException;
import com.logistics.office.mapper.RegionalOfficeMapper;
import com.logistics.office.repository.RegionalOfficeRepository;
import com.logistics.office.service.RegionalOfficeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionalOfficeServiceImpl implements RegionalOfficeService {

    private final RegionalOfficeRepository repository;

    public RegionalOfficeServiceImpl(RegionalOfficeRepository repository) {
        this.repository = repository;
    }

    @Override
    public RegionalOfficeResponse create(RegionalOfficeRequest request) {

        if (repository.existsByRegionalCode(request.getRegionalCode())) {
            throw new ResourceAlreadyExistsException("Regional code already exists");
        }

        RegionalOffice entity = RegionalOfficeMapper.toEntity(request);

        return RegionalOfficeMapper.toResponse(repository.save(entity));
    }

    @Override
    public RegionalOfficeResponse getById(Long id) {
        RegionalOffice entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regional office not found"));

        return RegionalOfficeMapper.toResponse(entity);
    }

    @Override
    public List<RegionalOfficeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(RegionalOfficeMapper::toResponse)
                .toList();
    }

    @Override
    public RegionalOfficeResponse update(Long id, RegionalOfficeRequest request) {

        RegionalOffice entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regional office not found"));

        RegionalOfficeMapper.updateEntity(entity, request);

        return RegionalOfficeMapper.toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        RegionalOffice entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regional office not found"));

        entity.setStatus("INACTIVE");
        repository.save(entity);
    }
    
    @Override
    public String getRegionCodeById(
            Long regionalId) {

        return repository
                .findById(regionalId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Region not found"))
                .getRegionalCode();
    }
}