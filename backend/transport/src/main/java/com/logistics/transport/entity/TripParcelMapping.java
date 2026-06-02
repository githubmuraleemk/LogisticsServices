package com.logistics.transport.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "trip_parcel_mapping",
       uniqueConstraints = @UniqueConstraint(columnNames = {"trackingId", "active"}))
public class TripParcelMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tripId;
    private String trackingId;

    @Enumerated(EnumType.STRING)
    private MappingStatus status; // LOADED, UNLOADED

    private Boolean active = true;

    private LocalDateTime loadedTime;
    private LocalDateTime unloadedTime;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTripId() {
		return tripId;
	}
	public void setTripId(String tripId) {
		this.tripId = tripId;
	}
	public String getTrackingId() {
		return trackingId;
	}
	public void setTrackingId(String trackingId) {
		this.trackingId = trackingId;
	}
	public MappingStatus getStatus() {
		return status;
	}
	public void setStatus(MappingStatus status) {
		this.status = status;
	}
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	public LocalDateTime getLoadedTime() {
		return loadedTime;
	}
	public void setLoadedTime(LocalDateTime loadedTime) {
		this.loadedTime = loadedTime;
	}
	public LocalDateTime getUnloadedTime() {
		return unloadedTime;
	}
	public void setUnloadedTime(LocalDateTime unloadedTime) {
		this.unloadedTime = unloadedTime;
	}
    
    
}
