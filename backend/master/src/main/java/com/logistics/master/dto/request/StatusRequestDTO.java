package com.logistics.master.dto.request;

import jakarta.validation.constraints.*;

public class StatusRequestDTO {

    @NotBlank(message = "Status code is required")
    @Size(max = 30)
    private String statusCode;

    @Size(max = 200)
    private String statusDescription;

    @Size(max = 20)
    private String statusType;

    private Integer sequenceOrder;

    private Boolean active;

    // Getters & Setters
    
    public StatusRequestDTO() {}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatusDescription() {
		return statusDescription;
	}

	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}

	public String getStatusType() {
		return statusType;
	}

	public void setStatusType(String statusType) {
		this.statusType = statusType;
	}

	public Integer getSequenceOrder() {
		return sequenceOrder;
	}

	public void setSequenceOrder(Integer sequenceOrder) {
		this.sequenceOrder = sequenceOrder;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}
    
    
}
