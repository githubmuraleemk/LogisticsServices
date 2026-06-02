package com.logistics.parcel.dto;

import java.time.LocalDateTime;

public class ParcelDetailsDTO {

    // Row 1
    private String trackingNumber;
    private String customerName;
    private String contactNumber;
    private LocalDateTime bookingDate;

    // Row 2
    private String bookingBranchName;
    private String bookingRegionalName;
    private String destinationRegionName;
    private String destinationBranchName;

    // Row 3
    private String articleName;
    private Integer quantity;
    private Double weight;
    private String paymentMode;
    private String deliveryType;
    private String statusName;

    // Row 4
    private String destinationAddress;

    // Future Billing Support
    private String paymentStatus;

    public ParcelDetailsDTO() {
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getBookingBranchName() {
        return bookingBranchName;
    }

    public void setBookingBranchName(String bookingBranchName) {
        this.bookingBranchName = bookingBranchName;
    }

    public String getBookingRegionalName() {
        return bookingRegionalName;
    }

    public void setBookingRegionalName(String bookingRegionalName) {
        this.bookingRegionalName = bookingRegionalName;
    }

    public String getDestinationRegionName() {
        return destinationRegionName;
    }

    public void setDestinationRegionName(String destinationRegionName) {
        this.destinationRegionName = destinationRegionName;
    }

    public String getDestinationBranchName() {
        return destinationBranchName;
    }

    public void setDestinationBranchName(String destinationBranchName) {
        this.destinationBranchName = destinationBranchName;
    }

    public String getArticleName() {
        return articleName;
    }

    public void setArticleName(String articleName) {
        this.articleName = articleName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
