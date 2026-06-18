package com.logistics.invoice.service;

import java.util.List;

import com.logistics.invoice.dto.InvoiceCreateRequest;
import com.logistics.invoice.dto.InvoiceResponse;

public interface InvoiceService {

    InvoiceResponse createInvoice(
            InvoiceCreateRequest request);

    InvoiceResponse getInvoiceById(
            Long invoiceId);

    InvoiceResponse getInvoiceByParcelId(
            Long parcelId); 
    
    InvoiceResponse getInvoiceByTrackingNumber(
            String trackingNumber);
    
    List<InvoiceResponse> getAllInvoices();
}