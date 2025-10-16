package com.forloop;

public class Main {

    public static void main(String[] args) {
        // Test cases
        testPrime(2);
        testPrime(3);
        testPrime(4);
        testPrime(10);
        testPrime(17);
        testPrime(15);
        testPrime(5);
        testPrime(97);
        testPrime(100);
        testPrime(-5);
        testPrime(0);
        testPrime(1);
        testPrime(3);
        testPrime(4);
    }

    private static void testPrime(int number) {
        System.out.println("Is " + number + " prime? " + isPrime(number));
    }

    public static boolean isPrime(int number) {
        if (number < 2) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        return isPrimeRecursive(number, 3);
    }

    private static boolean isPrimeRecursive(int number, int divisor) {
        if (divisor * divisor > number) {
            return true;
        }
        if (number % divisor == 0) {
            return false;
        }
        // Skip even numbers by adding 2 each time
        return isPrimeRecursive(number, divisor + 2);
    }
}
