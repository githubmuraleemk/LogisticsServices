package com.logistics.office.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegionalOfficeRequest {

    @NotBlank
    @Size(max = 10)
    private String regionalCode;

    @NotBlank
    private String regionalName;

    private String city;
    private String state;
    private String postalCode;
    private String address;
    private String phone;

    // Getters & Setters

    public String getRegionalCode() { return regionalCode; }
    public void setRegionalCode(String regionalCode) { this.regionalCode = regionalCode; }

    public String getRegionalName() { return regionalName; }
    public void setRegionalName(String regionalName) { this.regionalName = regionalName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
