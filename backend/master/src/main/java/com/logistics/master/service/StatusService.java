package com.logistics.master.service;

import java.util.List;
import com.logistics.master.dto.request.StatusRequestDTO;
import com.logistics.master.dto.response.StatusResponseDTO;

public interface StatusService {

    StatusResponseDTO create(StatusRequestDTO dto);

    StatusResponseDTO getById(Long id);

    List<StatusResponseDTO> getAll();

    StatusResponseDTO update(Long id, StatusRequestDTO dto);

    void delete(Long id);

    List<StatusResponseDTO> getActiveByType(String statusType); // dropdown
    
    StatusResponseDTO getByCode(String statusCode);
}
