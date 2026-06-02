package com.logistics.parcel.dto;

public class ParcelSummaryDTO {

    private Long parcelId;
    private String trackingNumber;
    private Double weight;
    private Long fromCity;
    private Long toCity;
    
    public ParcelSummaryDTO() {}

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

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Long getFromCity() {
		return fromCity;
	}

	public void setFromCity(Long fromCity) {
		this.fromCity = fromCity;
	}

	public Long getToCity() {
		return toCity;
	}

	public void setToCity(Long toCity) {
		this.toCity = toCity;
	}
    
    
}
