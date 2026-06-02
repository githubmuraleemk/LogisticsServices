package com.logistics.billing.controller;

import com.logistics.billing.dto.InvoiceRequestDTO;
import com.logistics.billing.dto.InvoiceResponseDTO;
import com.logistics.billing.service.InvoiceService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/billing/invoices")
//@CrossOrigin
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    // 🔹 CREATE INVOICE
    @PostMapping
    public ResponseEntity<InvoiceResponseDTO> create(
            @RequestBody InvoiceRequestDTO request,
            @RequestHeader(value = "Authorization", required = false) String token) {

        validateToken(token);

        InvoiceResponseDTO response = service.createInvoice(request, token);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 🔹 GET ALL INVOICES
    @GetMapping
    public ResponseEntity<List<InvoiceResponseDTO>> getAll(
            @RequestHeader(value = "Authorization", required = false) String token) {

        validateToken(token);

        List<InvoiceResponseDTO> list = service.getAllInvoices(token);

        return ResponseEntity.ok(list);
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponseDTO> getById(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String token) {

        validateToken(token);

        InvoiceResponseDTO dto = service.getInvoiceById(id, token);

        return ResponseEntity.ok(dto);
    }

    // 🔹 GET BY CUSTOMER
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<InvoiceResponseDTO>> getByCustomer(
            @PathVariable Long customerId,
            @RequestHeader(value = "Authorization", required = false) String token) {

        validateToken(token);

        List<InvoiceResponseDTO> list =
                service.getInvoicesByCustomer(customerId, token);

        return ResponseEntity.ok(list);
    }

    // 🔐 COMMON TOKEN VALIDATION
    private void validateToken(String token) {

        if (token == null || token.isBlank()) {
            throw new RuntimeException("Missing Authorization header");
        }

        if (!token.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Authorization format. Expected Bearer token");
        }
    }
}