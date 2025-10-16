package com.code;

public class Main {
    public static void main(String[] args) {

       int highScorePosition = calculateHighScorePosition(1500);
       displayHighestScorePosition("Tim", highScorePosition);

       highScorePosition = calculateHighScorePosition(1000);
       displayHighestScorePosition("Bob", highScorePosition);

       highScorePosition = calculateHighScorePosition(500);
       displayHighestScorePosition("Percy", highScorePosition);

       highScorePosition = calculateHighScorePosition(100);
       displayHighestScorePosition("Gilbert", highScorePosition);

        highScorePosition = calculateHighScorePosition(25);
        displayHighestScorePosition("James", highScorePosition);

       highScorePosition = calculateHighScorePosition(1000);
       displayHighestScorePosition("Louise", highScorePosition);

    }

    public static void displayHighestScorePosition(String playerName, int highScorePosition){
        System.out.println(playerName + " managed to get into position " + highScorePosition + " on the high score table");
    }

    public static int calculateHighScorePosition(int playerScore){
        int position = 4;
        if (playerScore >= 1000){
            position = 1;
        } else if (playerScore >= 500){
            position = 2;
        } else if (playerScore >= 100){
            position = 3;
        }
        return position;
    }
}