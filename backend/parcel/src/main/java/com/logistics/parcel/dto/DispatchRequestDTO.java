package com.logistics.parcel.dto;

public class DispatchRequestDTO {

    private String trackingNumber;
    private Long vehicleId;
    private Long fromBranchId;
    private Long toRegionalId;
    
	public DispatchRequestDTO() {
		super();
	}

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

	public Long getFromBranchId() {
		return fromBranchId;
	}

	public void setFromBranchId(Long fromBranchId) {
		this.fromBranchId = fromBranchId;
	}

	public Long getToRegionalId() {
		return toRegionalId;
	}

	public void setToRegionalId(Long toRegionalId) {
		this.toRegionalId = toRegionalId;
	}
	
	

    // getters/setters
    
}
