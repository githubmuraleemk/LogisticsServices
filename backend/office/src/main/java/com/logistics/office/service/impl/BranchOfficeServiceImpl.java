package com.logistics.office.service.impl;

import com.logistics.office.dto.request.BranchOfficeRequest;
import com.logistics.office.dto.response.BranchDropdownResponse;
import com.logistics.office.dto.response.BranchOfficeResponse;
import com.logistics.office.entity.BranchOffice;
import com.logistics.office.entity.RegionalOffice;
import com.logistics.office.exception.ResourceAlreadyExistsException;
import com.logistics.office.exception.ResourceNotFoundException;
import com.logistics.office.mapper.BranchOfficeMapper;
import com.logistics.office.repository.BranchOfficeRepository;
import com.logistics.office.repository.RegionalOfficeRepository;
import com.logistics.office.service.BranchOfficeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchOfficeServiceImpl implements BranchOfficeService {

    private final BranchOfficeRepository branchRepo;
    private final RegionalOfficeRepository regionalRepo;

    public BranchOfficeServiceImpl(BranchOfficeRepository branchRepo,
                                   RegionalOfficeRepository regionalRepo) {
        this.branchRepo = branchRepo;
        this.regionalRepo = regionalRepo;
    }

    @Override
    public BranchOfficeResponse create(BranchOfficeRequest request) {

        if (branchRepo.existsByBranchCode(request.getBranchCode())) {
            throw new ResourceAlreadyExistsException("Branch code already exists");
        }

        RegionalOffice regional = regionalRepo.findById(request.getRegionalId())
                .orElseThrow(() -> new ResourceNotFoundException("Regional office not found"));

        BranchOffice entity = BranchOfficeMapper.toEntity(request, regional);

        return BranchOfficeMapper.toResponse(branchRepo.save(entity));
    }

    @Override
    public BranchOfficeResponse getById(Long id) {
        BranchOffice entity = branchRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));

        return BranchOfficeMapper.toResponse(entity);
    }

    @Override
    public List<BranchOfficeResponse> getAll() {
        return branchRepo.findAll()
                .stream()
                .map(BranchOfficeMapper::toResponse)
                .toList();
    }

    @Override
    public BranchOfficeResponse update(Long id, BranchOfficeRequest request) {

        BranchOffice entity = branchRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));

        BranchOfficeMapper.updateEntity(entity, request);

        return BranchOfficeMapper.toResponse(branchRepo.save(entity));
    }

    @Override
    public void delete(Long id) {
        BranchOffice entity = branchRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found"));

        entity.setStatus("INACTIVE");
        branchRepo.save(entity);
    }

    @Override
    public List<BranchOfficeResponse> getByRegionalId(Long regionalId) {

        return branchRepo.findByRegionalOffice_RegionalId(regionalId)
                .stream()
                .map(BranchOfficeMapper::toResponse)
                .toList();
    }
    
    @Override
    public List<BranchOfficeResponse> filterBranches(Long regionalId, String city, String status) {

        // Default status
        if (status == null || status.isBlank()) {
            status = "ACTIVE";
        }

        // Validate regional office
        if (!regionalRepo.existsById(regionalId)) {
            throw new ResourceNotFoundException("Regional office not found");
        }

        List<BranchOffice> branches = branchRepo.filterBranches(regionalId, city, status);

        return branches.stream()
                .map(BranchOfficeMapper::toResponse)
                .toList();
    }
    
    
    @Override
    public List<BranchDropdownResponse> getDropdownByRegionalId(Long regionalId) {

        if (!regionalRepo.existsById(regionalId)) {
            throw new ResourceNotFoundException("Regional office not found");
        }

        return branchRepo.findDropdownByRegionalId(regionalId);
    }
}
