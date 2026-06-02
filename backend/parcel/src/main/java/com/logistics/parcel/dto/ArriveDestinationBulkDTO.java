package com.logistics.parcel.dto;

import java.util.List;

public class ArriveDestinationBulkDTO {
	
	private List<String> trackingNumbers;

    private Long regionalId;
    
    public ArriveDestinationBulkDTO() {}

	public List<String> getTrackingNumbers() {
		return trackingNumbers;
	}

	public void setTrackingNumbers(List<String> trackingNumbers) {
		this.trackingNumbers = trackingNumbers;
	}

	public Long getRegionalId() {
		return regionalId;
	}

	public void setRegionalId(Long regionalId) {
		this.regionalId = regionalId;
	}    

}
