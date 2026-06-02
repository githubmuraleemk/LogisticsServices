package com.logistics.billing.service;

import com.logistics.billing.entity.Payment;
import com.logistics.billing.exception.PaymentNotFoundException;
import com.logistics.billing.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    // 🔹 GET ALL PAYMENTS
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    // 🔹 GET PAYMENT BY ID
    public Payment getPaymentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id: " + id));
    }
}
