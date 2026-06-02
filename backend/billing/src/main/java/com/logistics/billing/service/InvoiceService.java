package com.logistics.billing.service;

import com.logistics.billing.dto.InvoiceRequestDTO;
import com.logistics.billing.dto.InvoiceResponseDTO;
import com.logistics.billing.dto.ParcelSummaryDTO;

import java.util.List;

public interface InvoiceService {

    InvoiceResponseDTO createInvoice(InvoiceRequestDTO request, String token);

    List<InvoiceResponseDTO> getAllInvoices(String token);

    InvoiceResponseDTO getInvoiceById(Long id, String token);

    List<InvoiceResponseDTO> getInvoicesByCustomer(Long customerId, String token);
    
    //List<ParcelSummaryDTO> getParcelsByIds(List<Long> ids);
}
