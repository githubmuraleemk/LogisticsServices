package com.logistics.invoice.repository;

import com.logistics.invoice.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository
        extends JpaRepository<Invoice, Long> {

    Optional<Invoice> findByParcelId(Long parcelId);

    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    boolean existsByParcelId(Long parcelId); 
    
    Optional<Invoice> findByTrackingNumber(
            String trackingNumber);
    
    List<Invoice> findAllByOrderByInvoiceDateDesc();
}
