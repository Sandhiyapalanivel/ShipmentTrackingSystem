package com.organization.Model;



public class Courier {

    protected String courierName;

    public Courier(String courierName) {
        this.courierName = courierName;
    }

    public String getCourierName() {
        return courierName;
    }

    public void setCourierName(String courierName) {
        this.courierName = courierName;
    }

    public void trackShipment(String trackingId) {
        System.out.println("Tracking from " + courierName);
    }
}