package com.logistics.parcel.dto;

import java.util.List;

public class OutForDeliveryBulkRequestDTO {

   // private List<String> trackingNumbers;
	
	private List<Long> parcelIds;

    private Long deliveryVehicleId;

    private Long branchId;

    public OutForDeliveryBulkRequestDTO() {
    }

   /*
    public List<String> getTrackingNumbers() {
        return trackingNumbers;
    }

    public void setTrackingNumbers(
            List<String> trackingNumbers) {

        this.trackingNumbers = trackingNumbers;
    }
    */

    public Long getDeliveryVehicleId() {
        return deliveryVehicleId;
    }

    public void setDeliveryVehicleId(
            Long deliveryVehicleId) {

        this.deliveryVehicleId = deliveryVehicleId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }
    
    public List<Long> getParcelIds() {
        return parcelIds;
    }

    public void setParcelIds(
            List<Long> parcelIds) {
        this.parcelIds = parcelIds;
    }
}
