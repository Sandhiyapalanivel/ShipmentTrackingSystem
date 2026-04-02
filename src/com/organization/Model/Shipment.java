package com.organization.Model;


public class Shipment {
    final String trackingId;
    private String status;
    private String location;

    public Shipment(String trackingId, String status, String location) {
        this.trackingId = trackingId;
        this.status = status;
        this.location = location;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getStatus() {
        return status;
    }

    public String getLocation() {
        return location;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}