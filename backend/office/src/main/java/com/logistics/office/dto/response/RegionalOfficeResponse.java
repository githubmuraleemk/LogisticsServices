package com.logistics.office.dto.response;

public class RegionalOfficeResponse {

    private Long regionalId;
    private String regionalCode;
    private String regionalName;
    private String city;
    private String state;
    private String postalCode;
    private String address;
    private String phone;
    private String status;

    // Getters & Setters

    public Long getRegionalId() { return regionalId; }
    public void setRegionalId(Long regionalId) { this.regionalId = regionalId; }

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

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
