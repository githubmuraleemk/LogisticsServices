package com.logistics.billing.dto;


import java.time.LocalDate;
import java.util.List;

public class InvoiceRequestDTO {

    private Long customerId;
    private LocalDate invoiceDate;
    private Double totalAmount;
    private String paymentStatus;

    private List<Long> parcelIds;

    public InvoiceRequestDTO() {}

    // Getters & Setters

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public List<Long> getParcelIds() { return parcelIds; }
    public void setParcelIds(List<Long> parcelIds) { this.parcelIds = parcelIds; }
}