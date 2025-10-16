package com.methods;

public class MainChallenge {

    public static void main(String[] args) {

        System.out.println("5ft, 8 inches = " + convertToCentimeters(5, 8) + " cm");
        System.out.println("6ft, 0 inches = " + convertToCentimeters(6, 0) + " cm");
        System.out.println("68 inches = " + convertToCentimeters(68) + " cm");
    }

    public static double convertToCentimeters(int feet, int inches){
        return convertToCentimeters((feet * 12) + inches);
    }

    public static double convertToCentimeters(int inches){
        return inches * 2.54;
    }

}
