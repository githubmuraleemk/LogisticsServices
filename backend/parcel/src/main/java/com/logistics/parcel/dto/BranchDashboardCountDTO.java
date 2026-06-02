package com.logistics.parcel.dto;

public class BranchDashboardCountDTO {

    private Long bookedCount;
    private Long arrivedCount;
    private Long readyForDeliveryCount;
    private Long outForDeliveryCount;
    private Long doorDeliveryCount;

    public Long getBookedCount() {
        return bookedCount;
    }

    public void setBookedCount(Long bookedCount) {
        this.bookedCount = bookedCount;
    }

    public Long getArrivedCount() {
        return arrivedCount;
    }

    public void setArrivedCount(Long arrivedCount) {
        this.arrivedCount = arrivedCount;
    }

    public Long getReadyForDeliveryCount() {
        return readyForDeliveryCount;
    }

    public void setReadyForDeliveryCount(Long readyForDeliveryCount) {
        this.readyForDeliveryCount = readyForDeliveryCount;
    }

    public Long getOutForDeliveryCount() {
        return outForDeliveryCount;
    }

    public void setOutForDeliveryCount(Long outForDeliveryCount) {
        this.outForDeliveryCount = outForDeliveryCount;
    }

    public Long getDoorDeliveryCount() {
        return doorDeliveryCount;
    }

    public void setDoorDeliveryCount(Long doorDeliveryCount) {
        this.doorDeliveryCount = doorDeliveryCount;
    }
}
