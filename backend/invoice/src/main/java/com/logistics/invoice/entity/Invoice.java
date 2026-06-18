package com.logistics.invoice.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "invoice_number", nullable = false, unique = true)
    private String invoiceNumber;

    @Column(name = "booking_date")
    private LocalDateTime bookingDate;

    @Column(name = "invoice_date")
    private LocalDateTime invoiceDate;

    @Column(name = "parcel_id")
    private Long parcelId;

    @Column(name = "tracking_number")
    private String trackingNumber;

    @Column(name = "regional_office_id")
    private Long regionalOfficeId;

    @Column(name = "branch_office_id")
    private Long branchOfficeId;

    @Column(name = "sender_name")
    private String senderName;

    @Column(name = "sender_mobile")
    private String senderMobile;

    @Column(name = "receiver_name")
    private String receiverName;

    @Column(name = "receiver_mobile")
    private String receiverMobile;

    @Column(name = "from_branch")
    private String fromBranch;

    @Column(name = "to_branch")
    private String toBranch;

    @Column(name = "actual_weight")
    private BigDecimal actualWeight;

    @Column(name = "charged_weight")
    private BigDecimal chargedWeight;

    @Column(name = "freight_charge")
    private BigDecimal freightCharge;

    @Column(name = "packing_charge")
    private BigDecimal packingCharge;

    @Column(name = "insurance_charge")
    private BigDecimal insuranceCharge;

    @Column(name = "gst_amount")
    private BigDecimal gstAmount;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "payment_mode")
    private String paymentMode;

    @Column(name = "status")
    private String status;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "regional_office_name")
    private String regionalOfficeName;

    @Column(name = "branch_office_name")
    private String branchOfficeName;

    @Column(name = "destination_region_name")
    private String destinationRegionName;

    @Column(name = "destination_branch_name")
    private String destinationBranchName;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "customer_mobile")
    private String customerMobile;
    
    @Column(name = "destination_address")
    private String destinationAddress;

    @Column(name = "destination_contact")
    private String destinationContact;
    

    @Column(name = "article_name")
    private String articleName;

    public Invoice() {
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}

	public LocalDateTime getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(LocalDateTime invoiceDate) {
		this.invoiceDate = invoiceDate;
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

	public Long getBranchOfficeId() {
		return branchOfficeId;
	}

	public void setBranchOfficeId(Long branchOfficeId) {
		this.branchOfficeId = branchOfficeId;
	}

	public String getSenderName() {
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getRegionalOfficeName() {
		return regionalOfficeName;
	}

	public void setRegionalOfficeName(String regionalOfficeName) {
		this.regionalOfficeName = regionalOfficeName;
	}

	public String getBranchOfficeName() {
		return branchOfficeName;
	}

	public void setBranchOfficeName(String branchOfficeName) {
		this.branchOfficeName = branchOfficeName;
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

    // Generate getters and setters
	
	
    
}
