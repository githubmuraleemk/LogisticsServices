package com.logistics.master.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "regional_office")
public class RegionalOffice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "regional_id")
    private Long regionalId;

    @Column(name = "regional_code", nullable = false, unique = true, length = 10)
    private String regionalCode;

    @Column(name = "regional_name", nullable = false, length = 100)
    private String regionalName;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "phone")
    private String phone;

    @Column(name = "status")
    private String status = "ACTIVE";

    public RegionalOffice() {}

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
