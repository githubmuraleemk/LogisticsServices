package com.logistics.master.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rate_card")
public class RateCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rate_id")
    private Long rateId;

    @Column(name = "article_id")
    private Long articleId;

    @Column(name = "from_zone_id")
    private Long fromZoneId;

    @Column(name = "to_zone_id")
    private Long toZoneId;

    @Column(name = "slab_id")
    private Long slabId;

    @Column(name = "base_price")
    private BigDecimal basePrice;

    @Column(name = "per_kg_price")
    private BigDecimal perKgPrice;

    @Column(name = "effective_from")
    private LocalDate effectiveFrom;

    @Column(name = "effective_to")
    private LocalDate effectiveTo;

    @Column(name = "status")
    private String status;

    // Getters & Setters
    public Long getRateId() { return rateId; }
    public void setRateId(Long rateId) { this.rateId = rateId; }

    public Long getArticleId() { return articleId; }
    public void setArticleId(Long articleId) { this.articleId = articleId; }

    public Long getFromZoneId() { return fromZoneId; }
    public void setFromZoneId(Long fromZoneId) { this.fromZoneId = fromZoneId; }

    public Long getToZoneId() { return toZoneId; }
    public void setToZoneId(Long toZoneId) { this.toZoneId = toZoneId; }

    public Long getSlabId() { return slabId; }
    public void setSlabId(Long slabId) { this.slabId = slabId; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public BigDecimal getPerKgPrice() { return perKgPrice; }
    public void setPerKgPrice(BigDecimal perKgPrice) { this.perKgPrice = perKgPrice; }

    public LocalDate getEffectiveFrom() { return effectiveFrom; }
    public void setEffectiveFrom(LocalDate effectiveFrom) { this.effectiveFrom = effectiveFrom; }

    public LocalDate getEffectiveTo() { return effectiveTo; }
    public void setEffectiveTo(LocalDate effectiveTo) { this.effectiveTo = effectiveTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}