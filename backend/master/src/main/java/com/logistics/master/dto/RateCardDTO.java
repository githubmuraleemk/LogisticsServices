package com.logistics.master.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RateCardDTO {

    private Long rateId;
    private Long articleId;
    private Long fromZoneId;
    private Long toZoneId;
    private Long slabId;
    private BigDecimal basePrice;
    private BigDecimal perKgPrice;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
    private String status;

    // Getters & Setters
    // (same pattern as above)
    public RateCardDTO() {}

	public Long getRateId() {
		return rateId;
	}

	public void setRateId(Long rateId) {
		this.rateId = rateId;
	}

	public Long getArticleId() {
		return articleId;
	}

	public void setArticleId(Long articleId) {
		this.articleId = articleId;
	}

	public Long getFromZoneId() {
		return fromZoneId;
	}

	public void setFromZoneId(Long fromZoneId) {
		this.fromZoneId = fromZoneId;
	}

	public Long getToZoneId() {
		return toZoneId;
	}

	public void setToZoneId(Long toZoneId) {
		this.toZoneId = toZoneId;
	}

	public Long getSlabId() {
		return slabId;
	}

	public void setSlabId(Long slabId) {
		this.slabId = slabId;
	}

	public BigDecimal getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(BigDecimal basePrice) {
		this.basePrice = basePrice;
	}

	public BigDecimal getPerKgPrice() {
		return perKgPrice;
	}

	public void setPerKgPrice(BigDecimal perKgPrice) {
		this.perKgPrice = perKgPrice;
	}

	public LocalDate getEffectiveFrom() {
		return effectiveFrom;
	}

	public void setEffectiveFrom(LocalDate effectiveFrom) {
		this.effectiveFrom = effectiveFrom;
	}

	public LocalDate getEffectiveTo() {
		return effectiveTo;
	}

	public void setEffectiveTo(LocalDate effectiveTo) {
		this.effectiveTo = effectiveTo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
