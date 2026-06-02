package com.logistics.billing.controller;

import com.logistics.billing.dto.*;
import com.logistics.billing.service.BillingService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/billing")
public class BillingController {

    private final BillingService service;

    public BillingController(BillingService service) {
        this.service = service;
    }

    // Calculate only
    @PostMapping("/calculate")
    public BillingResponse calculate(@RequestBody BillingRequest request) {
        return service.calculateAmount(request);
    }

    // Calculate + Save Payment + Invoice
    @PostMapping("/pay")
    public BillingResponse pay(@RequestBody BillingRequest request) {
    	System.out.println("**************INCOMING BILLING REQUEST: " + request);
    	System.out.println("ParcelId:..... " + request.getParcelId());
    	System.out.println("CustomerId:..... " + request.getCustomerId());
    	System.out.println("ArticleId:..... " + request.getArticleId());
        return service.createPayment(request);
    }
}
