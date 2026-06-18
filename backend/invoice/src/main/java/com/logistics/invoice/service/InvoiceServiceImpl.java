package com.logistics.invoice.service;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.logistics.invoice.dto.InvoiceCreateRequest;
import com.logistics.invoice.dto.InvoiceResponse;
import com.logistics.invoice.entity.Invoice;
import com.logistics.invoice.exception.InvoiceAlreadyExistsException;
import com.logistics.invoice.exception.InvoiceNotFoundException;
import com.logistics.invoice.mapper.InvoiceMapper;
import com.logistics.invoice.repository.InvoiceRepository;
import com.logistics.invoice.util.InvoiceNumberGenerator;

@Service
@Transactional
public class InvoiceServiceImpl
        implements InvoiceService {

    private final InvoiceRepository repository;
    private final InvoiceMapper mapper;

    public InvoiceServiceImpl(
            InvoiceRepository repository,
            InvoiceMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public InvoiceResponse createInvoice(
            InvoiceCreateRequest request) {

        if (repository.existsByParcelId(
                request.getParcelId())) {

            throw new InvoiceAlreadyExistsException(
                    "Invoice already exists for parcel : "
                            + request.getParcelId());
        }

        Invoice invoice = mapper.toEntity(request);

        invoice.setInvoiceDate(LocalDateTime.now());

        invoice.setCreatedAt(LocalDateTime.now());

        invoice.setStatus("CREATED");

        Invoice savedInvoice =
                repository.save(invoice);
        
        String regionalCode = request.getRegionalCode();

        if (regionalCode == null
                || regionalCode.isBlank()) {

            regionalCode = "GEN";
        }

        String invoiceNumber =
                InvoiceNumberGenerator.generate(
                        regionalCode,
                        savedInvoice.getId());

        savedInvoice.setInvoiceNumber(
                invoiceNumber);

        savedInvoice.setUpdatedAt(
                LocalDateTime.now());

        savedInvoice =
                repository.save(savedInvoice);

        return mapper.toResponse(savedInvoice);
    }

    @Override
    public InvoiceResponse getInvoiceById(
            Long invoiceId) {

        Invoice invoice =
                repository.findById(invoiceId)
                        .orElseThrow(() ->
                                new InvoiceNotFoundException(
                                        "Invoice not found : "
                                                + invoiceId));

        return mapper.toResponse(invoice);
    }

    @Override
    public InvoiceResponse getInvoiceByParcelId(
            Long parcelId) {

        Invoice invoice =
                repository.findByParcelId(parcelId)
                        .orElseThrow(() ->
                                new InvoiceNotFoundException(
                                        "Invoice not found for parcel : "
                                                + parcelId));

        return mapper.toResponse(invoice);
    }
    
    @Override
    public InvoiceResponse getInvoiceByTrackingNumber(
            String trackingNumber) {

        Invoice invoice =
                repository.findByTrackingNumber(
                        trackingNumber)
                .orElseThrow(() ->
                        new InvoiceNotFoundException(
                                "Invoice not found for tracking number : "
                                        + trackingNumber));

        return mapper.toResponse(invoice);
    }
    
    @Override
    public List<InvoiceResponse> getAllInvoices() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    
    /* If required in Sorted Order 
    @Override
    public List<InvoiceResponse> getAllInvoices() {

        return repository
                .findAllByOrderByInvoiceDateDesc()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    */
}
