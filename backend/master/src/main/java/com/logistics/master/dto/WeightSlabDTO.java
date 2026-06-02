package com.logistics.master.dto;

import java.math.BigDecimal;

public class WeightSlabDTO {

    private Long slabId;
    private BigDecimal minWeight;
    private BigDecimal maxWeight;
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
