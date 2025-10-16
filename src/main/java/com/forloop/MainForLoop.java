package com.forloop;

public class MainForLoop {

    public static void main(String[] args) {

    for(double rate = 2.0; rate <= 5.0; rate++){
        double interestAmount = calculateInterest(10000, rate);
        System.out.println("10,000 at " + rate + "% interest =  $" + interestAmount);
       }
        System.out.println("\n");
    for(double i = 7.5;  i <= 10; i += 0.25){
        if(i > 8.5){
            break;

//        if(i < 8.5) {
//            continue;

        }
        double interestAmount = calculateInterest(10000, i);
        System.out.println("10,000 at " + i + "% interest = $" + interestAmount);
        }

    }

    public static double calculateInterest(double amount, double interestRate){
        return (amount * (interestRate / 100));
    }
}
