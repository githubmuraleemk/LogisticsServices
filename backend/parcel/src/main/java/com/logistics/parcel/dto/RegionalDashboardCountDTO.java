package com.logistics.parcel.dto;

public class RegionalDashboardCountDTO {

	private long bookedCount;

	private long readyForDestinationCount;

	private long arrivedCount;

	private long readyForBranchCount;

	public long getBookedCount() {
		return bookedCount;
	}

	public void setBookedCount(long bookedCount) {
		this.bookedCount = bookedCount;
	}

	public long getReadyForDestinationCount() {
		return readyForDestinationCount;
	}

	public void setReadyForDestinationCount(long readyForDestinationCount) {
		this.readyForDestinationCount = readyForDestinationCount;
	}

	public long getArrivedCount() {
		return arrivedCount;
	}

	public void setArrivedCount(long arrivedCount) {
		this.arrivedCount = arrivedCount;
	}

	public long getReadyForBranchCount() {
		return readyForBranchCount;
	}

	public void setReadyForBranchCount(long readyForBranchCount) {
		this.readyForBranchCount = readyForBranchCount;
	}
}
