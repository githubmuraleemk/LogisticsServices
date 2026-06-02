package com.logistics.parcel.dto;

public class BillingRequest {

    private Long parcelId;
    private Long customerId;
    private Long articleId;
    private Double weight;
    private Long fromRegionalId;
    private Long toRegionalId;
    private Integer quantity;
    private String paymentMode;
    
    
	public BillingRequest() {
		
	}
	public Long getParcelId() {
		return parcelId;
	}
	public void setParcelId(Long parcelId) {
		this.parcelId = parcelId;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public Long getArticleId() {
		return articleId;
	}
	public void setArticleId(Long articleId) {
		this.articleId = articleId;
	}
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
	}
	public Long getFromRegionalId() {
		return fromRegionalId;
	}
	public void setFromRegionalId(Long fromRegionalId) {
		this.fromRegionalId = fromRegionalId;
	}
	public Long getToRegionalId() {
		return toRegionalId;
	}
	public void setToRegionalId(Long toRegionalId) {
		this.toRegionalId = toRegionalId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	
	
	

    // Getters & Setters
    
    
}
