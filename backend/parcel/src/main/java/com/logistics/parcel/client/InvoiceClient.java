package com.logistics.parcel.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.logistics.parcel.dto.InvoiceCreateRequest;
import com.logistics.parcel.dto.InvoiceResponse;

@FeignClient(
        name = "invoice",
        url = "${invoice.service.url}")
public interface InvoiceClient {

    @PostMapping("/api/v1/invoices")
    InvoiceResponse createInvoice(
            @RequestBody InvoiceCreateRequest request);
}
