package com.logistics.parcel.dto;

public class ParcelResponseDTO {
    private String trackingNumber;
    private String message;
    private Long parcelId;
    private Double totalAmount;
    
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
	
	
    
    
}
