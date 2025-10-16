package com.controlflow;

public class MainSwitch {

    public static void main(String[] args) {

        int switchValue = 7;
        switch (switchValue){
            case 1:
                System.out.println("Value is 1");
                break;
            case 2:
                System.out.println("Value is 2");
                break;
            case 3:
                System.out.println("Value is 3");
                break;
            case 4:  case 5: case 6:
                System.out.println("Value is 4, 5 or 6");
                System.out.println("Actually it was a " + switchValue);
                break;
            default:
                System.out.println("Value was not present in switchValue");
                break;
        }
    }
}
