package com.logistics.parcel.dto;

import java.util.List;

public class DispatchToBranchBulkRequestDTO {

    private List<String> trackingNumbers;

    private Long vehicleId;

    private Long fromRegionalId;

    private Long toBranchId;

    public DispatchToBranchBulkRequestDTO() {
    }

    public List<String> getTrackingNumbers() {
        return trackingNumbers;
    }

    public void setTrackingNumbers(
            List<String> trackingNumbers) {

        this.trackingNumbers = trackingNumbers;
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

    public void setFromRegionalId(
            Long fromRegionalId) {

        this.fromRegionalId = fromRegionalId;
    }

    public Long getToBranchId() {
        return toBranchId;
    }

    public void setToBranchId(Long toBranchId) {
        this.toBranchId = toBranchId;
    }
}
