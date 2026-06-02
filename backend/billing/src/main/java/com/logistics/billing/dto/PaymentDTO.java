package com.logistics.billing.dto;

import java.time.LocalDateTime;

public class PaymentDTO {

    private Long paymentId;
    private Long parcelId;
    private String paymentMode;
    private Double amount;
    private String paymentStatus;
    private LocalDateTime paymentDate;
    private Double calculatedAmount;
    private Double taxAmount;
    private Double totalAmount;

    public PaymentDTO() {}

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public Long getParcelId() { return parcelId; }
    public void setParcelId(Long parcelId) { this.parcelId = parcelId; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }

    public Double getCalculatedAmount() { return calculatedAmount; }
    public void setCalculatedAmount(Double calculatedAmount) { this.calculatedAmount = calculatedAmount; }

    public Double getTaxAmount() { return taxAmount; }
    public void setTaxAmount(Double taxAmount) { this.taxAmount = taxAmount; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
}
