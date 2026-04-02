package com.organization.Model;


public class BlueDart extends Courier {

    public BlueDart() {
        super("BlueDart");
    }

    @Override
    public void trackShipment(String trackingId) {
        System.out.println("BlueDart tracking for ID: " + trackingId);
    }
}
