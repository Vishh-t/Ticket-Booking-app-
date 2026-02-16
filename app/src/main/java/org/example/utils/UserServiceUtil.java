package org.example.utils;

import org.mindrot.jbcrypt.BCrypt;

import java.util.Map;

public class UserServiceUtil {

    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    public static Boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    public static void printMenu() {
        System.out.println("Choose from the Following options : ");
        System.out.println("Option 1. Sign Up ");
        System.out.println("Option 2. Log In ");
        System.out.println("Option 3. Fetch Bookings ");
        System.out.println("Option 4. Search Trains ");
        System.out.println("Option 5. Book a Seat ");
        System.out.println("Option 6. Cancel my Booking : ");
        System.out.println("Option 7. Exit from the program ");
    }

    public static String getStationTime(Map<String, String> stationTimes, String stationName) {
        // Try exact match first
        if (stationTimes.containsKey(stationName)) {
            return stationTimes.get(stationName);
        }

        // Try case-insensitive match
        for (String key : stationTimes.keySet()) {
            if (key.equalsIgnoreCase(stationName)) {
                return stationTimes.get(key);
            }
        }

        return "N/A";
    }


}
