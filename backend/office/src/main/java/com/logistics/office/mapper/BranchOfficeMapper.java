package com.logistics.office.mapper;

import com.logistics.office.dto.request.BranchOfficeRequest;
import com.logistics.office.dto.response.BranchOfficeResponse;
import com.logistics.office.entity.BranchOffice;
import com.logistics.office.entity.RegionalOffice;

public class BranchOfficeMapper {

    public static BranchOffice toEntity(BranchOfficeRequest request, RegionalOffice regional) {

        BranchOffice entity = new BranchOffice();
        entity.setBranchCode(request.getBranchCode());
        entity.setBranchName(request.getBranchName());
        entity.setCity(request.getCity());
        entity.setPostalCode(request.getPostalCode());
        entity.setAddress(request.getAddress());
        entity.setPhone(request.getPhone());
        entity.setRegionalOffice(regional);
        entity.setStatus("ACTIVE");

        return entity;
    }

    public static BranchOfficeResponse toResponse(BranchOffice entity) {

        BranchOfficeResponse res = new BranchOfficeResponse();
        res.setBranchId(entity.getBranchId());
        res.setRegionalId(entity.getRegionalOffice().getRegionalId());
        res.setBranchCode(entity.getBranchCode());
        res.setBranchName(entity.getBranchName());
        res.setCity(entity.getCity());
        res.setPostalCode(entity.getPostalCode());
        res.setAddress(entity.getAddress());
        res.setPhone(entity.getPhone());
        res.setStatus(entity.getStatus());

        return res;
    }

    public static void updateEntity(BranchOffice entity, BranchOfficeRequest request) {
        entity.setBranchName(request.getBranchName());
        entity.setCity(request.getCity());
        entity.setPostalCode(request.getPostalCode());
        entity.setAddress(request.getAddress());
        entity.setPhone(request.getPhone());
    }
}
