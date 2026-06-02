package com.logistics.office.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BranchOfficeRequest {

    @NotNull
    private Long regionalId;

    @Size(max = 10)
    private String branchCode;

    private String branchName;
    private String city;
    private String postalCode;
    private String address;
    private String phone;

    // Getters & Setters

    public Long getRegionalId() { return regionalId; }
    public void setRegionalId(Long regionalId) { this.regionalId = regionalId; }

    public String getBranchCode() { return branchCode; }
    public void setBranchCode(String branchCode) { this.branchCode = branchCode; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
