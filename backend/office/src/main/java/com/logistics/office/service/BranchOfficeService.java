package com.logistics.office.service;

import com.logistics.office.dto.request.BranchOfficeRequest;
import com.logistics.office.dto.response.BranchDropdownResponse;
import com.logistics.office.dto.response.BranchOfficeResponse;

import java.util.List;

public interface BranchOfficeService {

    BranchOfficeResponse create(BranchOfficeRequest request);

    BranchOfficeResponse getById(Long id);

    List<BranchOfficeResponse> getAll();

    BranchOfficeResponse update(Long id, BranchOfficeRequest request);

    void delete(Long id);

    List<BranchOfficeResponse> getByRegionalId(Long regionalId);
    
    List<BranchDropdownResponse> getDropdownByRegionalId(Long regionalId);
    
    List<BranchOfficeResponse> filterBranches(Long regionalId, String city, String status);
}
