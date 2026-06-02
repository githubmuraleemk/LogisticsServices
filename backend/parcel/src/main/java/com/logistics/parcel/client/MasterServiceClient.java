package com.logistics.parcel.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.logistics.parcel.dto.StatusResponseDTO;

@FeignClient(name = "master-service", url = "http://localhost:8095")
public interface MasterServiceClient {

    @GetMapping("/api/v1/master/status/code/{statusCode}")
    StatusResponseDTO getStatusByCode(
        @PathVariable("statusCode") String statusCode);
    
    
}
