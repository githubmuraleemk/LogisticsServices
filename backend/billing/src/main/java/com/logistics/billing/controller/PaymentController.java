package com.logistics.billing.controller;

import com.logistics.billing.dto.PaymentDTO;
import com.logistics.billing.entity.Payment;
import com.logistics.billing.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // 🔹 GET ALL
    @GetMapping
    public List<PaymentDTO> getAllPayments() {
        return service.getAllPayments()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public PaymentDTO getPaymentById(@PathVariable Long id) {
        return mapToDTO(service.getPaymentById(id));
    }

    // ======================
    // 🔹 MAPPING METHODS
    // ======================

    private PaymentDTO mapToDTO(Payment p) {
        PaymentDTO dto = new PaymentDTO();
        dto.setPaymentId(p.getPaymentId());
        dto.setParcelId(p.getParcelId());
        dto.setPaymentMode(p.getPaymentMode());
        dto.setAmount(p.getAmount());
        dto.setPaymentStatus(p.getPaymentStatus());
        dto.setPaymentDate(p.getPaymentDate());
        dto.setCalculatedAmount(p.getCalculatedAmount());
        dto.setTaxAmount(p.getTaxAmount());
        dto.setTotalAmount(p.getTotalAmount());
        return dto;
    }
}
