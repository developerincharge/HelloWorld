package com.methods;

public class OverloadedMethodChallenge {
    
    public static void main(String[] args) {
        // Test the first method (inches to centimeters)
        double centimeters1 = convertToCentimeters(68); // 68 inches
        System.out.println("68 inches = " + centimeters1 + " cm");
        
        // Test the second method (feet and inches to centimeters)
        double centimeters2 = convertToCentimeters(5, 8); // 5 feet, 8 inches
        System.out.println("5 feet, 8 inches = " + centimeters2 + " cm");
        
        // Test with another example
        double centimeters3 = convertToCentimeters(6, 0); // 6 feet
        System.out.println("6 feet, 0 inches = " + centimeters3 + " cm");
    }
    
    // First overloaded method: converts inches to centimeters
    public static double convertToCentimeters(int inches) {
        // 1 inch = 2.54 cm
        return inches * 2.54;
    }
    
    // Second overloaded method: converts feet and inches to centimeters
    public static double convertToCentimeters(int feet, int inches) {
        // Convert feet to inches (1 foot = 12 inches)
        int totalInches = (feet * 12) + inches;
        
        // Call the first method to convert total inches to centimeters
        return convertToCentimeters(totalInches);
    }
}