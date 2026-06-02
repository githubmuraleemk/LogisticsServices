package com.logistics.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.billing.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {}