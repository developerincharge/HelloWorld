package com.methods;

public class Main {
    public static void main(String[] args) {

        System.out.println(getDurationString(3945)); // first test case
        System.out.println(getDurationString(65, 45)); // second test case
        System.out.println(getDurationString(3605)); // third test case
        System.out.println(getDurationString(30, 45)); // fourth test case
        System.out.println(getDurationString(61, 5)); //  fifth test case  - 01h 02m 05s

        // Test invalid cases
        System.out.println(getDurationString(-5)); // Invalid seconds value
        System.out.println(getDurationString(10, 65)); // Invalid seconds value
        System.out.println(getDurationString(-5));    // Invalid seconds valu
        System.out.println(getDurationString(-5, 30)); // Invalid minutes value



    }

    public static String getDurationString(int seconds){
        if(seconds < 0){
            return "Invalid data for seconds value: "+seconds + " Seconds must integer value and >= 0.";
        }
            int minutes = seconds / 60;
            int remainingSeconds = seconds % 60;

         return  getDurationString(minutes, remainingSeconds);
    }

    public static String getDurationString(int minutes, int seconds){
        if(minutes < 0 || seconds < 0 || seconds > 59){
            return "Invalid data for seconds value: "+seconds + " Seconds value must be between 0 and 59 and >= 0, No negative values allowed. Minutes must be between 0 and 59";
        }

        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;

        return   hours + " hours " + remainingMinutes + " minutes " + seconds + "  Seconds " ;
    }
}
