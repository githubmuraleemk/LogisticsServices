package com.logistics.parcel.dto;

import java.util.List;

public class DeliverParcelBulkRequestDTO {

    private List<String> trackingNumbers;

    private Long branchId;
      
	public DeliverParcelBulkRequestDTO() {
    }

    public List<String> getTrackingNumbers() {
        return trackingNumbers;
    }

    public void setTrackingNumbers(
            List<String> trackingNumbers) {

        this.trackingNumbers = trackingNumbers;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }
    
    
}
