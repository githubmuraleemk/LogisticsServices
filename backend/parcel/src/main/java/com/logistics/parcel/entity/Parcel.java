package com.logistics.parcel.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "parcel")

public class Parcel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parcelId;

    private String trackingNumber;

    private Long customerId;
    private Long bookingBranchId;
    private Long bookingRegionalId;

    private Long destinationRegionId;
    private Long destinationBranchId;

    private Long articleId;
    private Integer quantity;
    private Double weight;

    private String paymentMode;
    private String deliveryType;

    private String destinationAddress;
    private String contactNumber;

    private Long statusId;

    private LocalDateTime bookingDate;
    
    public Parcel() {}

	

	public Long getParcelId() {
		return parcelId;
	}

	public void setParcelId(Long parcelId) {
		this.parcelId = parcelId;
	}

	public String getTrackingNumber() {
		return trackingNumber;
	}

	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public Long getBookingBranchId() {
		return bookingBranchId;
	}

	public void setBookingBranchId(Long bookingBranchId) {
		this.bookingBranchId = bookingBranchId;
	}

	public Long getBookingRegionalId() {
		return bookingRegionalId;
	}

	public void setBookingRegionalId(Long bookingRegionalId) {
		this.bookingRegionalId = bookingRegionalId;
	}

	public Long getDestinationRegionId() {
		return destinationRegionId;
	}

	public void setDestinationRegionId(Long destinationRegionId) {
		this.destinationRegionId = destinationRegionId;
	}

	public Long getDestinationBranchId() {
		return destinationBranchId;
	}

	public void setDestinationBranchId(Long destinationBranchId) {
		this.destinationBranchId = destinationBranchId;
	}

	public Long getArticleId() {
		return articleId;
	}

	public void setArticleId(Long articleId) {
		this.articleId = articleId;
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

	public String getDestinationAddress() {
		return destinationAddress;
	}

	public void setDestinationAddress(String destinationAddress) {
		this.destinationAddress = destinationAddress;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public Long getStatusId() {
		return statusId;
	}

	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}
    
    
}