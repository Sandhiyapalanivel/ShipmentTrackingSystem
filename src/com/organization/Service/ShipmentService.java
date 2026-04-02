package com.organization.Service;




import com.organization.Expection.ShipmentNotFoundException;
import com.organization.Model.Shipment;
import com.organization.Model.TrackingRecord;
import com.organization.Repository.ShipmentRepository;
import com.organization.Repository.TrackingRepository;
import com.organization.util.ApiUtil;

import java.time.LocalDateTime;
import java.util.List;



public class ShipmentService {

    private ShipmentRepository shipmentRepo = new ShipmentRepository();
    private TrackingRepository trackingRepo = new TrackingRepository();

    public void trackShipment(String trackingId) {

        Shipment shipment;

        if (!shipmentRepo.exists(trackingId)) {
            // Simulate API fetch
            String status = ApiUtil.getRandomStatus();
            String location = ApiUtil.getRandomLocation();

            shipment = new Shipment(trackingId, status, location);
            shipmentRepo.save(shipment);

            System.out.println("New Shipment Added!");
        } else {
            shipment = shipmentRepo.findById(trackingId);
        }

        display(shipment);
    }

    public void updateShipment(String trackingId) throws ShipmentNotFoundException {

        Shipment shipment = shipmentRepo.findById(trackingId);

        if (shipment == null) {
            throw new ShipmentNotFoundException("Shipment not found!");
        }

        String newStatus = ApiUtil.getRandomStatus();
        String newLocation = ApiUtil.getRandomLocation();

        shipment.setStatus(newStatus);
        shipment.setLocation(newLocation);

        // Save tracking history
        TrackingRecord record = new TrackingRecord(
                trackingId,
                newStatus,
                LocalDateTime.now()
        );

        trackingRepo.saveRecord(record);

        System.out.println("Shipment Updated!");
        display(shipment);
    }

    public void viewHistory(String trackingId) throws ShipmentNotFoundException {

        if (!shipmentRepo.exists(trackingId)) {
            throw new ShipmentNotFoundException("Shipment not found!");
        }

        List<TrackingRecord> history = trackingRepo.getHistory(trackingId);

        System.out.println("Tracking History:");
        for (TrackingRecord record : history) {
            System.out.println(
                    record.getStatus() + " at " + record.getTimestamp()
            );
        }
    }

    private void display(Shipment shipment) {
        System.out.println("\nTracking ID: " + shipment.getTrackingId());
        System.out.println("Status: " + shipment.getStatus());
        System.out.println("Location: " + shipment.getLocation());
        System.out.println("---------------------------");
    }
}