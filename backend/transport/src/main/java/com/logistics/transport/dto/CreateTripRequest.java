package com.logistics.transport.dto;

public class CreateTripRequest {
    private String vehicleNumber;
    private String fromLocation;
    private String toLocation;
    
    
    
	public CreateTripRequest(String vehicleNumber, String fromLocation, String toLocation) {
		
		this.vehicleNumber = vehicleNumber;
		this.fromLocation = fromLocation;
		this.toLocation = toLocation;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getFromLocation() {
		return fromLocation;
	}
	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}
	public String getToLocation() {
		return toLocation;
	}
	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}
    
    
}
