package com.logistics.transport.dto;


public class VehicleDTO {
    private Long vehicleId;
    private String vehicleNumber;
    private String vehicleType;
    private Integer capacity;
    private String status;
    private Long driverId;
    private String driverName;
    private String driverMobile;
    
    public VehicleDTO() {}

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getDriverId() {
		return driverId;
	}

	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
	
	public String getDriverName() {
	    return driverName;
	}

	public void setDriverName(
	        String driverName) {
	    this.driverName = driverName;
	}

	public String getDriverMobile() {
	    return driverMobile;
	}

	public void setDriverMobile(
	        String driverMobile) {
	    this.driverMobile =
	            driverMobile;
	}
    
    
}
