package com.logistics.parcel.dto;

import jakarta.validation.constraints.*;

public class ParcelRequestDTO {

    @NotNull
    private Long customerId;

    @NotNull
    private Long bookingBranchId;
    
    @NotNull
    private Long bookingRegionalId; 
    

    public Long getBookingRegionalId() {
		return bookingRegionalId;
	}


	public void setBookingRegionalId(Long bookingRegionalId) {
		this.bookingRegionalId = bookingRegionalId;
	}

	@NotNull
    private Long destinationRegionId;

    @NotNull
    private Long destinationBranchId;

    @NotNull
    private Long articleId;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @Positive
    private Double weight;

    @NotBlank
    private String paymentMode;

    @NotBlank
    private String deliveryType;

    private String destinationAddress;

    @NotBlank
    private String contactNumber;
    
    public ParcelRequestDTO() {}

	
    /*
    public ParcelRequestDTO(@NotNull Long customerId, @NotNull Long bookingBranchId, @NotNull Long destinationRegionId,
			@NotNull Long destinationBranchId, @NotNull Long articleId, @NotNull @Positive Integer quantity,
			@NotNull @Positive Double weight, @NotBlank String paymentMode, @NotBlank String deliveryType,
			String destinationAddress, @NotBlank String contactNumber) {
		super();
		this.customerId = customerId;
		this.bookingBranchId = bookingBranchId;
		this.destinationRegionId = destinationRegionId;
		this.destinationBranchId = destinationBranchId;
		this.articleId = articleId;
		this.quantity = quantity;
		this.weight = weight;
		this.paymentMode = paymentMode;
		this.deliveryType = deliveryType;
		this.destinationAddress = destinationAddress;
		this.contactNumber = contactNumber;
	}
	*/
	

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
    
    
}
