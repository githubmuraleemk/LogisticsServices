package com.logistics.billing.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "regional_office")
public class RegionalOffice {

    @Id
    @Column(name = "regional_id")
    private Long regionalId;

    @Column(name = "zone_id")
    private Long zoneId;

    public RegionalOffice() {}

    public Long getRegionalId() { return regionalId; }
    public void setRegionalId(Long regionalId) { this.regionalId = regionalId; }

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }
}
