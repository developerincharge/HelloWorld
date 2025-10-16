package com.methods;

public class SecondAndMinutesChallenge {

    public static void main(String[] args) {
        // Test cases
















        System.out.println(getDurationString(3945));  // 1h 01m 01s
        System.out.println(getDurationString(65));    // 00h 01m 05s
        System.out.println(getDurationString(3600));  // 1h 00m 00s
        System.out.println(getDurationString(61, 5)); // 01h 02m 05s
        System.out.println(getDurationString(30, 45)); // 00h 30m 45s
        
        // Test invalid cases
        System.out.println(getDurationString(-5));    // Invalid seconds value
        System.out.println(getDurationString(10, 65)); // Invalid seconds value
        System.out.println(getDurationString(-5, 30)); // Invalid minutes value
    }

    // First method: takes only seconds
    public static String getDurationString(int seconds) {
        if (seconds < 0) {
            return "Invalid seconds value: " + seconds + ". Seconds must be >= 0.";
        }
        
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        
        // Call the second method with calculated minutes and remaining seconds
        return getDurationString(minutes, remainingSeconds);
    }

    // Second method: takes minutes and seconds
    public static String getDurationString(int minutes, int seconds) {
        if (minutes < 0) {
            return "Invalid minutes value: " + minutes + ". Minutes must be >= 0.";
        }
        if (seconds < 0 || seconds > 59) {
            return "Invalid seconds value: " + seconds + ". Seconds must be between 0 and 59.";
        }
        
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;
        
        // Format to always show two digits for hours, minutes, and seconds
        return String.format("%02dh %02dm %02ds", hours, remainingMinutes, seconds);
    }
}