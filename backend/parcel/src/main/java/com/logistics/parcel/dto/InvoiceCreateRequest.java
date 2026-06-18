package com.logistics.parcel.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InvoiceCreateRequest {

    private LocalDateTime bookingDate;
    private Long parcelId;
    private String trackingNumber;
    private Long regionalOfficeId;
    private String regionalOfficeName;
    private Long branchOfficeId;
    private String branchOfficeName;

    /*
    private String senderName;
    private String senderMobile;
    private String receiverName;
    private String receiverMobile;
    */

    private String fromBranch;
    private String toBranch;
    private BigDecimal actualWeight;
    private BigDecimal chargedWeight;

    private BigDecimal freightCharge;
    private BigDecimal packingCharge;
    private BigDecimal insuranceCharge;
    private BigDecimal gstAmount;
    private BigDecimal totalAmount;

    private String paymentMode;

    private Long createdBy;

    private String destinationRegionName;
    private String destinationBranchName;

    private String customerName;
    private String customerMobile;
    private String destinationAddress;
    private String destinationContact;

    private String articleName;
    private String regionalCode;
    

    public InvoiceCreateRequest() {
    }
    
    public String getRegionalCode() {
		return regionalCode;
	}

	public void setRegionalCode(String regionalCode) {
		this.regionalCode = regionalCode;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}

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

	public Long getRegionalOfficeId() {
		return regionalOfficeId;
	}

	public void setRegionalOfficeId(Long regionalOfficeId) {
		this.regionalOfficeId = regionalOfficeId;
	}

	public String getRegionalOfficeName() {
		return regionalOfficeName;
	}

	public void setRegionalOfficeName(String regionalOfficeName) {
		this.regionalOfficeName = regionalOfficeName;
	}

	public Long getBranchOfficeId() {
		return branchOfficeId;
	}

	public void setBranchOfficeId(Long branchOfficeId) {
		this.branchOfficeId = branchOfficeId;
	}

	public String getBranchOfficeName() {
		return branchOfficeName;
	}

	public void setBranchOfficeName(String branchOfficeName) {
		this.branchOfficeName = branchOfficeName;
	}

	
	/*public String getSenderName() {
		return senderName;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public String getSenderMobile() {
		return senderMobile;
	}

	public void setSenderMobile(String senderMobile) {
		this.senderMobile = senderMobile;
	}

	public String getReceiverName() {
		return receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getReceiverMobile() {
		return receiverMobile;
	}

	public void setReceiverMobile(String receiverMobile) {
		this.receiverMobile = receiverMobile;
	}
	*/

	public String getFromBranch() {
		return fromBranch;
	}

	public void setFromBranch(String fromBranch) {
		this.fromBranch = fromBranch;
	}

	public String getToBranch() {
		return toBranch;
	}

	public void setToBranch(String toBranch) {
		this.toBranch = toBranch;
	}

	public BigDecimal getActualWeight() {
		return actualWeight;
	}

	public void setActualWeight(BigDecimal actualWeight) {
		this.actualWeight = actualWeight;
	}

	public BigDecimal getChargedWeight() {
		return chargedWeight;
	}

	public void setChargedWeight(BigDecimal chargedWeight) {
		this.chargedWeight = chargedWeight;
	}

	public BigDecimal getFreightCharge() {
		return freightCharge;
	}

	public void setFreightCharge(BigDecimal freightCharge) {
		this.freightCharge = freightCharge;
	}

	public BigDecimal getPackingCharge() {
		return packingCharge;
	}

	public void setPackingCharge(BigDecimal packingCharge) {
		this.packingCharge = packingCharge;
	}

	public BigDecimal getInsuranceCharge() {
		return insuranceCharge;
	}

	public void setInsuranceCharge(BigDecimal insuranceCharge) {
		this.insuranceCharge = insuranceCharge;
	}

	public BigDecimal getGstAmount() {
		return gstAmount;
	}

	public void setGstAmount(BigDecimal gstAmount) {
		this.gstAmount = gstAmount;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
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

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerMobile() {
		return customerMobile;
	}

	public void setCustomerMobile(String customerMobile) {
		this.customerMobile = customerMobile;
	}

	public String getArticleName() {
		return articleName;
	}

	public void setArticleName(String articleName) {
		this.articleName = articleName;
	}

	public String getDestinationAddress() {
		return destinationAddress;
	}

	public void setDestinationAddress(String destinationAddress) {
		this.destinationAddress = destinationAddress;
	}

	public String getDestinationContact() {
		return destinationContact;
	}

	public void setDestinationContact(String destinationContact) {
		this.destinationContact = destinationContact;
	}
	

    // getters setters
    
}
