package model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Random;

public class CrapsModel {

    private static final String INITIAL_STATUS = "Place a bet and roll the dice!";
    private static final int DEFAULT_BET = 10;

    private final PropertyChangeSupport changes = new PropertyChangeSupport(this);

    private final Random random = new Random();
    private int myDie1, myDie2;
    private int myPoint = 0;
    private int myBankroll;
    private int myBet;
    private String myStatusMessage = INITIAL_STATUS;
    private boolean myGameOver = false;
    private boolean myBankrollSet = false;
    private boolean myBetPlaced = false;

    public void resetGame() {
        int oldBankroll = myBankroll;
        int oldBet = myBet;
        int oldPoint = myPoint;
        boolean oldGameOver = myGameOver;

        myDie1 = 0;
        myDie2 = 0;
        myPoint = 0;
        myBankroll = 0;
        myBet = DEFAULT_BET;
        myStatusMessage = INITIAL_STATUS;
        myGameOver = false;
        myBankrollSet = false;
        myBetPlaced = false;

        changes.firePropertyChange("bankroll", oldBankroll, myBankroll);
        changes.firePropertyChange("bet", oldBet, myBet);
        changes.firePropertyChange("point", oldPoint, myPoint);
        changes.firePropertyChange("gameOver", oldGameOver, myGameOver);
    }

    public void setBet(int theNewBet) {
        if (theNewBet > 0 && theNewBet <= myBankroll) {
            int oldBet = myBet;
            myBet = theNewBet;
            changes.firePropertyChange("bet", oldBet, theNewBet);
        }
    }

    public void setBankroll(int theBankroll) {
        myBankroll = theBankroll;
        myBankrollSet = true;
    }

    public boolean placeBet(int theBet) {
        if (myGameOver || myBetPlaced || theBet <= 0 || theBet > myBankroll) {
            return false;
        }
        int oldBankroll = myBankroll;
        int oldBet = myBet;

        myBankroll -= theBet;
        myBet = theBet;
        myBetPlaced = true;
        myStatusMessage = "Bet placed. Roll the dice!";

        changes.firePropertyChange("bankroll", oldBankroll, myBankroll);
        changes.firePropertyChange("bet", oldBet, myBet);
        changes.firePropertyChange("betPlaced", false, true);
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
                myBankroll += myBet * 2;          // payout: stake back plus winnings
                myStatusMessage = "Natural " + sum + "! You win!";
                resolved = true;
            } else if (sum == 2 || sum == 3 || sum == 12) {
                myStatusMessage = "Craps (" + sum + ")! You lose!";   // bet already deducted
                resolved = true;
            } else {
                myPoint = sum;
                myStatusMessage = "Point is set to " + myPoint + ". Roll again!";
            }
        } else {
            if (sum == myPoint) {
                myBankroll += myBet * 2;
                myStatusMessage = "Hit the point (" + myPoint + ")! You win!";
                myPoint = 0;
                resolved = true;
            } else if (sum == 7) {
                myStatusMessage = "Seven-out! You lose!";
                myPoint = 0;                       // see note below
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

    // no longer myBankroll > 0

    // Getters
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

    public void addPropertyChangeListener(PropertyChangeListener l) {
        changes.addPropertyChangeListener(l);
    }
    public void removePropertyChangeListener(PropertyChangeListener l) {
        changes.removePropertyChangeListener(l);
    }
}
