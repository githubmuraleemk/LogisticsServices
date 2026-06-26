package com.logistics.parcel.dto;

import java.time.LocalDateTime;

public class ParcelResponseDTO {
    private String trackingNumber;
    private String message;
    private Long parcelId;
    private Double totalAmount;
    private String invoiceNumber;
    private LocalDateTime bookingDate;
    private Long invoiceId;    
    
    
    public ParcelResponseDTO() {}
    
	/*
    public ParcelResponseDTO(String trackingNumber, String message) {
		super();
		this.trackingNumber = trackingNumber;
		this.message = message;
	}
	*/
    
    

	public String getTrackingNumber() {
		return trackingNumber;
	}

	public Long getParcelId() {
		return parcelId;
	}

	public void setParcelId(Long parcelId) {
		this.parcelId = parcelId;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}

	public Long getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}
	
	
	
	
    
    
}
