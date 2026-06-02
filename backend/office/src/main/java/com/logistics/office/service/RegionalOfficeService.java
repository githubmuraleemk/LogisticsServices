package com.logistics.office.service;

import com.logistics.office.dto.request.RegionalOfficeRequest;
import com.logistics.office.dto.response.RegionalOfficeResponse;

import java.util.List;

public interface RegionalOfficeService {

    RegionalOfficeResponse create(RegionalOfficeRequest request);

    RegionalOfficeResponse getById(Long id);

    List<RegionalOfficeResponse> getAll();

    RegionalOfficeResponse update(Long id, RegionalOfficeRequest request);

    void delete(Long id);
    
    String getRegionCodeById(Long id);
}
