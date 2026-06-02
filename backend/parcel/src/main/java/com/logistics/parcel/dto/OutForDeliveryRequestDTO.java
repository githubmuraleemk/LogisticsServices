package com.logistics.parcel.dto;

public class OutForDeliveryRequestDTO {

    private String trackingNumber;
    private Long deliveryVehicleId; // or delivery executive later
    private Long branchId;

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public Long getDeliveryVehicleId() {
        return deliveryVehicleId;
    }

    public void setDeliveryVehicleId(Long deliveryVehicleId) {
        this.deliveryVehicleId = deliveryVehicleId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }
}
