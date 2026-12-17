package model;

import java.util.Random;

public class CrapsModel {

    private static final String INITIAL_STATUS = "Place a bet and roll the dice!";
    private static final int DEFAULT_BET = 10;
    private static final int DEFAULT_BANKROLL = 100;

    private final Random random = new Random();
    private int myPlayerWins, myHouseWins;
    private int myDie1, myDie2;
    private int myPoint = 0;
    private int myBankroll = DEFAULT_BANKROLL;
    private int myBet = DEFAULT_BET;
    private String myStatusMessage = INITIAL_STATUS;
    private boolean myGameOver = false;
    private boolean myBankrollSet = false;
    private boolean myBetPlaced = false;

    public void resetGame() {
        myPlayerWins = 0;
        myHouseWins = 0;
        myDie1 = 0;
        myDie2 = 0;
        myPoint = 0;
        myBankroll = DEFAULT_BANKROLL;
        myBet = DEFAULT_BET;
        myStatusMessage = INITIAL_STATUS;
        myGameOver = false;
        myBankrollSet = false;
        myBetPlaced = false;
    }

    public void setBankroll(int theBankroll) {
        myBankroll = theBankroll;
        myBankrollSet = true;
    }

    public boolean placeBet(int theBet) {
        if (myGameOver || myBetPlaced || theBet <= 0 || theBet > myBankroll) {
            return false;
        }

        myBankroll -= theBet;
        myBet = theBet;
        myBetPlaced = true;
        myStatusMessage = "Bet placed. Roll the dice!";
        return true;
    }

    public void rollDice() {
        if (myGameOver || !myBetPlaced) {
            return;
        }

        myDie1 = random.nextInt(6) + 1;
        myDie2 = random.nextInt(6) + 1;
        int sum = myDie1 + myDie2;
        boolean resolved = false;

        if (myPoint == 0) {
            if (sum == 7 || sum == 11) {
                myBankroll += myBet * 2;
                myStatusMessage = "Natural " + sum + "! You win $" + myBet * 2 + "!";
                myBet = myBet * 2;
                myPlayerWins++;
                resolved = true;
            } else if (sum == 2 || sum == 3 || sum == 12) {
                myStatusMessage = "Craps (" + sum + ")! You lose!";
                myHouseWins++;
                resolved = true;
            } else {
                myPoint = sum;
                myStatusMessage = "Point is set to " + myPoint + ". Roll again!";
            }
        } else {
            if (sum == myPoint) {
                myBankroll += myBet * 2;
                myStatusMessage = "Hit the point (" + myPoint + ")! You win $" + myBet * 2 + "!";
                myPlayerWins++;
                myBet = myBet * 2;
                myPoint = 0;
                resolved = true;
            } else if (sum == 7) {
                myStatusMessage = "Seven-out! You lose!";
                myHouseWins++;
                myPoint = 0;
                resolved = true;
            } else {
                myStatusMessage = "Rolled " + sum + ". Keep rolling for " + myPoint + ".";
            }
        }

        if (resolved) {
            myBetPlaced = false;
            if (myBankroll <= 0) {
                myBankroll = 0;
                myGameOver = true;
                myStatusMessage = "Bankrupt! Start a new game from the menu.";
            } else if (myBet > myBankroll) {
                myBet = myBankroll;
            }
        }
    }

    public int getPlayerWins() {
        return myPlayerWins;
    }
    public int getHouseWins() {
        return myHouseWins;
    }
    public int getDie1() {
        return myDie1;
    }
    public int getDie2() {
        return myDie2;
    }
    public int getPoint() {
        return myPoint;
    }
    public int getBankroll() {
        return myBankroll;
    }
    public int getBet() {
        return myBet;
    }
    public String getStatusMessage() {
        return myStatusMessage;
    }
    public boolean isGameOver() {
        return myGameOver;
    }
    public boolean isBetPlaced() {
        return myBetPlaced;
    }
    public boolean isBankrollSet() {
        return myBankrollSet;
    }

}
