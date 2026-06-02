package com.logistics.master.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "weight_slab")
public class WeightSlab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "slab_id")
    private Long slabId;

    @Column(name = "min_weight")
    private BigDecimal minWeight;

    @Column(name = "max_weight")
    private BigDecimal maxWeight;

    @Column(name = "description")
    private String description;

    // Getters & Setters
    public Long getSlabId() { return slabId; }
    public void setSlabId(Long slabId) { this.slabId = slabId; }

    public BigDecimal getMinWeight() { return minWeight; }
    public void setMinWeight(BigDecimal minWeight) { this.minWeight = minWeight; }

    public BigDecimal getMaxWeight() { return maxWeight; }
    public void setMaxWeight(BigDecimal maxWeight) { this.maxWeight = maxWeight; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}