package com.logistics.master.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "zone_master")
public class ZoneMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "zone_id")
    private Long zoneId;   

    @Column(name = "zone_name")
    private String zoneName;

    @Column(name = "description")
    private String description;    

    public ZoneMaster() {}

    public Long getZoneId() {
        return zoneId;
    }

    public void setZoneId(Long zoneId) {
        this.zoneId = zoneId;
    }
    
    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    
}
