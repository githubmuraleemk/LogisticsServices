package com.logistics.billing.service.impl;

import com.logistics.billing.client.CustomerClient;
import com.logistics.billing.client.ParcelClient;
import com.logistics.billing.dto.*;
import com.logistics.billing.entity.*;
import com.logistics.billing.exception.InvoiceNotFoundException;
import com.logistics.billing.repository.*;
import com.logistics.billing.service.InvoiceService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private static final Logger log = LoggerFactory.getLogger(InvoiceServiceImpl.class);

    private final CustomerInvoiceRepository invoiceRepo;
    private final InvoiceParcelRepository parcelRepo;
    private final CustomerClient customerClient;
    private final ParcelClient parcelClient;

    public InvoiceServiceImpl(CustomerInvoiceRepository invoiceRepo,
                              InvoiceParcelRepository parcelRepo,
                              CustomerClient customerClient,
                              ParcelClient parcelClient) {
        this.invoiceRepo = invoiceRepo;
        this.parcelRepo = parcelRepo;
        this.customerClient = customerClient;
        this.parcelClient = parcelClient;
    }

    // ================= CREATE =================
    @Override
    public InvoiceResponseDTO createInvoice(InvoiceRequestDTO request, String token) {

        CustomerInvoice invoice = new CustomerInvoice();
        invoice.setCustomerId(request.getCustomerId());
        invoice.setInvoiceDate(request.getInvoiceDate());
        invoice.setTotalAmount(request.getTotalAmount());
        invoice.setPaymentStatus(request.getPaymentStatus());

        CustomerInvoice saved = invoiceRepo.save(invoice);

        if (request.getParcelIds() != null && !request.getParcelIds().isEmpty()) {
            List<InvoiceParcel> mappings = request.getParcelIds()
                    .stream()
                    .map(pid -> {
                        InvoiceParcel ip = new InvoiceParcel();
                        ip.setInvoiceId(saved.getInvoiceId());
                        ip.setParcelId(pid);
                        return ip;
                    })
                    .toList();

            parcelRepo.saveAll(mappings); // ✅ batch insert
        }

        return mapToResponse(saved, token);
    }

    // ================= FETCH ALL =================
    @Override
    public List<InvoiceResponseDTO> getAllInvoices(String token) {

        List<CustomerInvoice> invoices = invoiceRepo.findAll();

        return invoices.stream()
                .map(inv -> mapToResponse(inv, token))
                .toList();
    }

    // ================= FETCH BY ID =================
    @Override
    public InvoiceResponseDTO getInvoiceById(Long id, String token) {

        CustomerInvoice inv = invoiceRepo.findById(id)
                .orElseThrow(() -> new InvoiceNotFoundException("Invoice not found"));

        return mapToResponse(inv, token);
    }

    // ================= FETCH BY CUSTOMER =================
    @Override
    public List<InvoiceResponseDTO> getInvoicesByCustomer(Long customerId, String token) {

        return invoiceRepo.findByCustomerId(customerId)
                .stream()
                .map(inv -> mapToResponse(inv, token))
                .toList();
    }

    // ================= CORE AGGREGATION =================
    private InvoiceResponseDTO mapToResponse(CustomerInvoice inv, String token) {

        InvoiceResponseDTO dto = new InvoiceResponseDTO();

        dto.setInvoiceId(inv.getInvoiceId());
        dto.setCustomerId(inv.getCustomerId());
        dto.setInvoiceDate(inv.getInvoiceDate());
        dto.setTotalAmount(inv.getTotalAmount());
        dto.setPaymentStatus(inv.getPaymentStatus());

        // 🔹 1. CUSTOMER NAME (FIXED TOKEN PROPAGATION)
        try {
            String customerName =
                    customerClient.getCustomerName(inv.getCustomerId()); // ✅ FIX

            dto.setCustomerName(customerName);

        } catch (Exception e) {
            log.error("❌ Customer API failed for customerId={} : {}",
                    inv.getCustomerId(), e.getMessage());
            dto.setCustomerName("Unknown");
        }

        // 🔹 2. PARCEL IDS
        List<Long> parcelIds = parcelRepo.findByInvoiceId(inv.getInvoiceId())
                .stream()
                .map(InvoiceParcel::getParcelId)
                .collect(Collectors.toList());

        dto.setParcelIds(parcelIds);

        // 🔹 3. PARCEL DETAILS (FIXED DEBUGGING)
        if (!parcelIds.isEmpty()) {
            try {
                List<ParcelSummaryDTO> parcelDetails =
                        parcelClient.getParcelDetails(parcelIds, token);

                dto.setParcels(parcelDetails);

            } catch (Exception e) {
                log.error("❌ Parcel API failed for invoiceId={} : {}",
                        inv.getInvoiceId(), e.getMessage());

                dto.setParcels(new ArrayList<>());
            }
        } else {
            dto.setParcels(new ArrayList<>());
        }

        return dto;
    }
}