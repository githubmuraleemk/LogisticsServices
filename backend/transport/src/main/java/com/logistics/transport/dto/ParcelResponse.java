package com.logistics.transport.dto;

public class ParcelResponse {
    private String trackingId;
    private String status;
	public ParcelResponse() {
		super();
	}
	public String getTrackingId() {
		return trackingId;
	}
	public void setTrackingId(String trackingId) {
		this.trackingId = trackingId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
