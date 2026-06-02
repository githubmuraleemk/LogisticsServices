package com.logistics.parcel.dto;

public class DeliverParcelRequestDTO {

    private String trackingNumber;
    private Long branchId; // or delivery agent location
	public String getTrackingNumber() {
		return trackingNumber;
	}
	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}
	public Long getBranchId() {
		return branchId;
	}
	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

    // getters & setters
    
}
