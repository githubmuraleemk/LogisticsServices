package com.logistics.parcel.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.logistics.parcel.dto.BillingRequest;
import com.logistics.parcel.dto.BillingResponse;

@FeignClient(name = "billing", url = "http://localhost:8094")
public interface BillingClient {

    @PostMapping("/api/v1/billing/pay")
    BillingResponse createPayment(@RequestBody BillingRequest request);
}
