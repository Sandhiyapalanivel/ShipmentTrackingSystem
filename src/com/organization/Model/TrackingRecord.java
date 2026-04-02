package com.organization.Model;


import java.time.LocalDateTime;

public class TrackingRecord {

    private String trackingId;
    private String status;
    private LocalDateTime timestamp;

    public TrackingRecord(String trackingId, String status, LocalDateTime timestamp) {
        this.trackingId = trackingId;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}