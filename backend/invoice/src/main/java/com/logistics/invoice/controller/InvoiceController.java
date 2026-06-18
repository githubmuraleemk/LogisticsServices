package com.logistics.invoice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.logistics.invoice.dto.InvoiceCreateRequest;
import com.logistics.invoice.dto.InvoiceResponse;
import com.logistics.invoice.service.InvoiceService;

@RestController
@RequestMapping("/api/v1/invoices")
@CrossOrigin(origins = "http://localhost:4200")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(
            InvoiceService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InvoiceResponse>
            createInvoice(
                    @RequestBody
                    InvoiceCreateRequest request) {

        return ResponseEntity.ok(
                service.createInvoice(request));
    }

    @GetMapping("/{invoiceId}")
    public ResponseEntity<InvoiceResponse>
            getInvoiceById(
                    @PathVariable Long invoiceId) {

        return ResponseEntity.ok(
                service.getInvoiceById(invoiceId));
    }

    @GetMapping("/parcel/{parcelId}")
    public ResponseEntity<InvoiceResponse>
            getInvoiceByParcelId(
                    @PathVariable Long parcelId) {

        return ResponseEntity.ok(
                service.getInvoiceByParcelId(parcelId));
    }

    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<InvoiceResponse>
            getInvoiceByTrackingNumber(
                    @PathVariable String trackingNumber) {

        return ResponseEntity.ok(
                service.getInvoiceByTrackingNumber(
                        trackingNumber));
    }
    
    @GetMapping
    public ResponseEntity<List<InvoiceResponse>>
            getAllInvoices() {
        return ResponseEntity.ok(
                service.getAllInvoices());
    }
}