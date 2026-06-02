package com.logistics.parcel.dto;

public class DispatchToDestinationRequestDTO {

    private String trackingNumber;
    private Long vehicleId;
    private Long fromRegionalId;
    private Long toRegionalId;
	public String getTrackingNumber() {
		return trackingNumber;
	}
	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}
	public Long getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}
	public Long getFromRegionalId() {
		return fromRegionalId;
	}
	public void setFromRegionalId(Long fromRegionalId) {
		this.fromRegionalId = fromRegionalId;
	}
	public Long getToRegionalId() {
		return toRegionalId;
	}
	public void setToRegionalId(Long toRegionalId) {
		this.toRegionalId = toRegionalId;
	}

    // getters/setters
    
    
}
