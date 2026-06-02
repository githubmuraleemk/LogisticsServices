package com.logistics.office.mapper;

import com.logistics.office.dto.request.RegionalOfficeRequest;
import com.logistics.office.dto.response.RegionalOfficeResponse;
import com.logistics.office.entity.RegionalOffice;

public class RegionalOfficeMapper {

    public static RegionalOffice toEntity(RegionalOfficeRequest request) {

        RegionalOffice entity = new RegionalOffice();
        entity.setRegionalCode(request.getRegionalCode());
        entity.setRegionalName(request.getRegionalName());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setPostalCode(request.getPostalCode());
        entity.setAddress(request.getAddress());
        entity.setPhone(request.getPhone());
        entity.setStatus("ACTIVE");

        return entity;
    }

    public static RegionalOfficeResponse toResponse(RegionalOffice entity) {

        RegionalOfficeResponse res = new RegionalOfficeResponse();
        res.setRegionalId(entity.getRegionalId());
        res.setRegionalCode(entity.getRegionalCode());
        res.setRegionalName(entity.getRegionalName());
        res.setCity(entity.getCity());
        res.setState(entity.getState());
        res.setPostalCode(entity.getPostalCode());
        res.setAddress(entity.getAddress());
        res.setPhone(entity.getPhone());
        res.setStatus(entity.getStatus());

        return res;
    }

    public static void updateEntity(RegionalOffice entity, RegionalOfficeRequest request) {
        entity.setRegionalName(request.getRegionalName());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setPostalCode(request.getPostalCode());
        entity.setAddress(request.getAddress());
        entity.setPhone(request.getPhone());
    }
}
