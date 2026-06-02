package com.logistics.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.billing.entity.InvoiceParcel;

public interface InvoiceParcelRepository extends JpaRepository<InvoiceParcel, Long> {
	List<InvoiceParcel> findByInvoiceId(Long invoiceId);
}
