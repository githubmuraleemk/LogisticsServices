package com.logistics.transport.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.logistics.transport.dto.ParcelResponse;
import com.logistics.transport.dto.ParcelStatusUpdateRequest;

@Component
public class ParcelClient {

    private final RestTemplate restTemplate;    

    public ParcelClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    @Value("${parcel.service.url}")
    private String baseUrl;

    // =============================
    // GET PARCEL DETAILS
    // =============================
    public ParcelResponse getParcel(String trackingId) {

        String url = baseUrl + "/" + trackingId;

        try {
            return restTemplate.getForObject(url, ParcelResponse.class);
        } catch (Exception ex) {
            throw new RuntimeException("Failed to fetch parcel details for: " + trackingId, ex);
        }
    }

    // =============================
    // UPDATE PARCEL STATUS
    // =============================
    /*
    public void updateParcelStatus(ParcelStatusUpdateRequest request) {

        String url = baseUrl + "/status-update";

        try {
            restTemplate.postForObject(url, request, Void.class);
        } catch (Exception ex) {
            throw new RuntimeException(
                "Failed to update parcel status for: " + request.getTrackingId(), ex
            );
        }
    }
    */
    
    public void updateParcelStatus(ParcelStatusUpdateRequest request) {
        try {
            restTemplate.postForEntity(
                    baseUrl + "/status-update",
                    request,
                    Void.class
            );
        } catch (Exception ex) {
            throw new RuntimeException(
                    "Failed to update parcel status for: "
                            + request.getTrackingId(),
                    ex
            );
        }
    }
}
