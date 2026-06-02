package com.logistics.parcel.dto;

import java.util.List;

public class DispatchBulkRequestDTO {
	
	 private List<String> trackingNumbers;

	    private Long vehicleId;

	    private Long fromBranchId;

	    private Long toRegionalId;

	    public DispatchBulkRequestDTO() {
	    }

		public List<String> getTrackingNumbers() {
			return trackingNumbers;
		}

		public void setTrackingNumbers(List<String> trackingNumbers) {
			this.trackingNumbers = trackingNumbers;
		}

		public Long getVehicleId() {
			return vehicleId;
		}

		public void setVehicleId(Long vehicleId) {
			this.vehicleId = vehicleId;
		}

		public Long getFromBranchId() {
			return fromBranchId;
		}

		public void setFromBranchId(Long fromBranchId) {
			this.fromBranchId = fromBranchId;
		}

		public Long getToRegionalId() {
			return toRegionalId;
		}

		public void setToRegionalId(Long toRegionalId) {
			this.toRegionalId = toRegionalId;
		}
	    
	    


}
