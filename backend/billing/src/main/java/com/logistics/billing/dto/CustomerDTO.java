package com.logistics.billing.dto;

public class CustomerDTO {
	
    private Long customerId;
    private String name;
    
    public CustomerDTO() {}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
    
    
}
