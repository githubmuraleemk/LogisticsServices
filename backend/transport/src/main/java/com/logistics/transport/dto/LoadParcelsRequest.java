package com.logistics.transport.dto;

import java.util.List;

public class LoadParcelsRequest {
    private List<String> trackingIds;

	public List<String> getTrackingIds() {
		return trackingIds;
	}

	public void setTrackingIds(List<String> trackingIds) {
		this.trackingIds = trackingIds;
	}
    
}