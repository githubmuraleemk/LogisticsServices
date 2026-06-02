package com.logistics.billing.client;

import java.util.ArrayList;
import java.util.List;

import com.logistics.billing.dto.ParcelSummaryDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Component
public class ParcelClient {

    private static final Logger log = LoggerFactory.getLogger(ParcelClient.class);

    private final RestTemplate restTemplate;

    // ✅ Move URL to application.properties
    @Value("${parcel.service.url}")
    private String parcelServiceUrl;

    public ParcelClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<ParcelSummaryDTO> getParcelDetails(List<Long> parcelIds, String token) {

        // 🔒 Basic validation
        if (parcelIds == null || parcelIds.isEmpty()) {
            return new ArrayList<>();
        }

        if (token == null || token.isBlank()) {
            throw new RuntimeException("Missing Authorization token while calling Parcel Service");
        }

        String url = parcelServiceUrl + "/bulk";

        HttpHeaders headers = new HttpHeaders();

        // ✅ Ensure proper Bearer format
        headers.set(HttpHeaders.AUTHORIZATION,
                token.startsWith("Bearer ") ? token : "Bearer " + token);

        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<List<Long>> request = new HttpEntity<>(parcelIds, headers);

        try {
            log.info("➡️ Calling Parcel Service: {} with parcelIds={}", url, parcelIds);

            ResponseEntity<List<ParcelSummaryDTO>> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            request,
                            new ParameterizedTypeReference<List<ParcelSummaryDTO>>() {}
                    );

            List<ParcelSummaryDTO> body = response.getBody();

            log.info("✅ Parcel Service Response received. Count={}",
                    body != null ? body.size() : 0);

            return body != null ? body : new ArrayList<>();

        } catch (HttpStatusCodeException ex) {

            log.error("❌ Parcel Service HTTP Error: status={}, body={}",
                    ex.getStatusCode(), ex.getResponseBodyAsString());

            throw new RuntimeException("Parcel Service returned error: " + ex.getStatusCode());

        } catch (Exception ex) {

            log.error("❌ Parcel Service Call Failed: {}", ex.getMessage(), ex);

            throw new RuntimeException("Parcel Service call failed", ex);
        }
    }
}