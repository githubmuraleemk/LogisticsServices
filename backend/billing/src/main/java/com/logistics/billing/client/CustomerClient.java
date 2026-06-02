package com.logistics.billing.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.logistics.billing.dto.CustomerDTO;

@Component
public class CustomerClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String BASE_URL = "http://localhost:8097/api/v1/customers";

    public String getCustomerName(Long customerId) {
        String url = BASE_URL + "/" + customerId;

        CustomerDTO response = restTemplate.getForObject(url, CustomerDTO.class);

        return response != null ? response.getName() : "Unknown";
    }
}
