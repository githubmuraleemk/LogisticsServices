package com.logistics.parcel.dto;

import java.util.List;

public class BulkArriveRequestDTO {
	
	 private List<String> trackingNumbers;

	    private Long regionalId;

	    public BulkArriveRequestDTO() {
	    }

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
