package com.logistics.tracking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "regional_office")
public class RegionalOffice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long regionalId;

    private String regionalName;

    private String regionalCode;

    private String address;

    private String phone;

    // Getters and Setters

    public Long getRegionalId() {
        return regionalId;
    }

    public void setRegionalId(Long regionalId) {
        this.regionalId = regionalId;
    }

    public String getRegionalName() {
        return regionalName;
    }

    public void setRegionalName(String regionalName) {
        this.regionalName = regionalName;
    }

    public String getRegionalCode() {
        return regionalCode;
    }

    public void setRegionalCode(String regionalCode) {
        this.regionalCode = regionalCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
