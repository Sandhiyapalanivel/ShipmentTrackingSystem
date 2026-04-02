package com.organization.Repository;




import com.organization.Model.TrackingRecord;

import java.util.*;

public class TrackingRepository {

    private Map<String, List<TrackingRecord>> trackingDB = new HashMap<>();

    public void saveRecord(TrackingRecord record) {
        trackingDB
                .computeIfAbsent(record.getTrackingId(), k -> new ArrayList<>())
                .add(record);
    }

    public List<TrackingRecord> getHistory(String trackingId) {
        return trackingDB.getOrDefault(trackingId, new ArrayList<>());
    }
}
