package com.organization.util;



import java.util.Random;

public class ApiUtil {

    private static String[] statuses = {
            "Shipped", "In Transit", "Out for Delivery", "Delivered"
    };

    private static String[] locations = {
           "Chennai", "Bangalore", "Hyderabad", "Delhi"
   };

    public static String getRandomStatus() {
        return statuses[new Random().nextInt(statuses.length)];
    }

    public static String getRandomLocation() {
       return locations[new Random().nextInt(locations.length)];
    }
}


