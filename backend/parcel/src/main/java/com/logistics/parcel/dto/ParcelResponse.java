package com.logistics.parcel.dto;

public class ParcelResponse {
	
	private Long parcelId; 
   	private String trackingId;
    private String status;
    
    
	public ParcelResponse() {
		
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

	 public Long getParcelId() {
			return parcelId;
		}
		public void setParcelId(Long parcelId) {
			this.parcelId = parcelId;
		}
    
    
}
