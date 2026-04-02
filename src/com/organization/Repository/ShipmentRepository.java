package com.organization.Repository;




import com.organization.Model.Shipment;

import java.util.HashMap;
import java.util.Map;

public class ShipmentRepository {

    private Map<String, Shipment> shipmentDB = new HashMap<>();

    public void save(Shipment shipment) {
        shipmentDB.put(shipment.getTrackingId(), shipment);
    }

    public Shipment findById(String trackingId) {
        return shipmentDB.get(trackingId);
    }

    public boolean exists(String trackingId) {
        return shipmentDB.containsKey(trackingId);
    }
}