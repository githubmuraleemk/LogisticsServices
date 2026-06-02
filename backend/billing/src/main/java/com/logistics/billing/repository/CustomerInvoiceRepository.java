package com.logistics.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.billing.entity.CustomerInvoice;

public interface CustomerInvoiceRepository extends JpaRepository<CustomerInvoice, Long> {
	List<CustomerInvoice> findByCustomerId(Long customerId);
}
