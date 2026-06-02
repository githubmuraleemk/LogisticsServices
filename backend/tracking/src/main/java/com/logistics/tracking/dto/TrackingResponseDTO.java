package com.logistics.tracking.dto;

import java.time.LocalDateTime;

public class TrackingResponseDTO {

    private String status;
    private String location;
    private LocalDateTime eventTime;
    private String remarks;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getEventTime() { return eventTime; }
    public void setEventTime(LocalDateTime eventTime) { this.eventTime = eventTime; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
