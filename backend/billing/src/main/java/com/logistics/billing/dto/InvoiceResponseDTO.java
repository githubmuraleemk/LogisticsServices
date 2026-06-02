package com.logistics.billing.dto;


import java.time.LocalDate;
import java.util.List;

public class InvoiceResponseDTO {

    private Long invoiceId;
    private Long customerId;
    private String customerName;   // ✅ NEW
    private LocalDate invoiceDate;
    private Double totalAmount;
    private String paymentStatus;

    private List<Long> parcelIds;
    private List<ParcelSummaryDTO> parcels; // ✅ NEW

    public InvoiceResponseDTO() {}

    // Getters & Setters

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public List<ParcelSummaryDTO> getParcels() {
		return parcels;
	}

	public void setParcels(List<ParcelSummaryDTO> parcels) {
		this.parcels = parcels;
	}

    public List<Long> getParcelIds() { return parcelIds; }
    public void setParcelIds(List<Long> parcelIds) { this.parcelIds = parcelIds; }
    
    
}