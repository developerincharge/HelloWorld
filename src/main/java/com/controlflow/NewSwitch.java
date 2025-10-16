package com.controlflow;

public class NewSwitch {


    public static void main(String[] args) {

        System.out.println(getQuarter("january"));
    }


    public static String getQuarter(String month){
        month = month.toUpperCase();
        return switch (month) {
            case "JANUARY", "FEBRUARY", "MARCH" -> { yield   "First Quarter";}
            case "APRIL", "MAY", "JUNE" -> "Second Quarter";
            case "JULY", "AUGUST", "SEPTEMBER" -> "Third Quarter";
            case "OCTOBER", "NOVEMBER", "DECEMBER" -> "Fourth Quarter";
            default ->  {
                String badResponse = month + " is not a valid month";
                yield badResponse;
            }
        };
    }
}
