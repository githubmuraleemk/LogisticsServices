package com.logistics.parcel.dto;

public class DispatchToBranchRequestDTO {

    private String trackingNumber;
    private Long vehicleId;
    private Long fromRegionalId;
    private Long toBranchId;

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

    public Long getToBranchId() {
        return toBranchId;
    }

    public void setToBranchId(Long toBranchId) {
        this.toBranchId = toBranchId;
    }
}
