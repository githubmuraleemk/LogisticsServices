package com.logistics.master.mapper;

import com.logistics.master.dto.request.StatusRequestDTO;
import com.logistics.master.dto.response.StatusResponseDTO;
import com.logistics.master.entity.StatusMaster;

public class StatusMapper {

    public static StatusMaster toEntity(StatusRequestDTO dto) {
        StatusMaster entity = new StatusMaster();
        entity.setStatusCode(dto.getStatusCode());
        entity.setStatusDescription(dto.getStatusDescription());
        entity.setStatusType(dto.getStatusType());
        entity.setSequenceOrder(dto.getSequenceOrder());
        entity.setActive(dto.getActive());
        return entity;
    }

    public static StatusResponseDTO toDTO(StatusMaster entity) {
        StatusResponseDTO dto = new StatusResponseDTO();
        dto.setStatusId(entity.getStatusId());
        dto.setStatusCode(entity.getStatusCode());
        dto.setStatusDescription(entity.getStatusDescription());
        dto.setStatusType(entity.getStatusType());
        dto.setSequenceOrder(entity.getSequenceOrder());
        dto.setActive(entity.getActive());
        return dto;
    }
}
