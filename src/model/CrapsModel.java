/*
 * TCSS 305 - Craps Game
 * Fall 2026
 */
package model;

import java.util.Random;

/**
 * CrapsModel holds the state and rules of a single-player game of craps.
 * It tracks the bankroll, the current bet, the point, the dice values,
 * the win counts, and the status message to display to the player.
 *
 * @author Dylan Bolin
 * @version 16 December 2026
 */
public class CrapsModel {

    /** The status message shown at the start of a game. */
    private static final String INITIAL_STATUS = "Place a bet and roll the dice!";

    /** The bet amount used when a new game starts. */
    private static final int DEFAULT_BET = 10;

    /** The bankroll used when a new game starts. */
    private static final int DEFAULT_BANKROLL = 100;

    /** The number of sides on each die. */
    private static final int NUM_DIE_SIDES = 6;

    /** The multiplier applied to a bet that wins (the stake plus the winnings). */
    private static final int PAYOUT_MULTIPLIER = 2;

    /** A come-out roll of 7 wins immediately. */
    private static final int NATURAL_SEVEN = 7;

    /** A come-out roll of 11 wins immediately. */
    private static final int NATURAL_ELEVEN = 11;

    /** A come-out roll of 2 (snake eyes) loses immediately. */
    private static final int SNAKE_EYES = 2;

    /** A come-out roll of 3 (ace deuce) loses immediately. */
    private static final int ACE_DEUCE = 3;

    /** A come-out roll of 12 (boxcars) loses immediately. */
    private static final int BOXCARS = 12;

    /** Rolling a 7 while a point is set loses the round. */
    private static final int SEVEN_OUT = 7;

    /** The random number generator used to roll the dice. */
    private final Random myRandom = new Random();

    /** The number of rounds won by the player and by the house. */
    private int myPlayerWins, myHouseWins;

    /** The values of the first and second die from the most recent roll. */
    private int myDie1, myDie2;

    /** The current point, or 0 if no point is set (come-out roll). */
    private int myPoint = 0;

    /** The amount of money the player has available. */
    private int myBankroll = DEFAULT_BANKROLL;

    /** The amount of the current or most recent bet. */
    private int myBet = DEFAULT_BET;

    /** The message describing the result of the last action. */
    private String myStatusMessage = INITIAL_STATUS;

    /** Whether the game has ended because the player is bankrupt. */
    private boolean myGameOver = false;

    /** Whether the player has chosen a starting bankroll. */
    private boolean myBankrollSet = false;

    /** Whether a bet is currently in play. */
    private boolean myBetPlaced = false;

    /**
     * Resets the model to its initial state, clearing scores, dice, point,
     * bankroll, and bet.
     */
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

    /**
     * Sets the player's starting bankroll and marks the bankroll as chosen.
     *
     * @param theBankroll the starting bankroll in dollars
     */
    public void setBankroll(final int theBankroll) {
        myBankroll = theBankroll;
        myBankrollSet = true;
    }

    /**
     * Places a bet by deducting it from the bankroll.
     *
     * @param theBet the amount to bet in dollars
     * @return true if the bet was accepted; false if the game is over, a bet is
     *         already placed, or the amount is not between 1 and the bankroll
     */
    public boolean placeBet(final int theBet) {
        if (myGameOver || myBetPlaced || theBet <= 0 || theBet > myBankroll) {
            return false;
        }

        myBankroll -= theBet;
        myBet = theBet;
        myBetPlaced = true;
        myStatusMessage = "Bet placed. Roll the dice!";
        return true;
    }

    /**
     * Rolls the two dice and applies the craps rules. On the come-out roll,
     * 7 or 11 wins, 2, 3, or 12 loses, and anything else sets the point. With
     * a point set, rolling the point wins and rolling 7 loses. Does nothing if
     * the game is over or no bet has been placed.
     */
    public void rollDice() {
        if (myGameOver || !myBetPlaced) {
            return;
        }

        myDie1 = myRandom.nextInt(NUM_DIE_SIDES) + 1;
        myDie2 = myRandom.nextInt(NUM_DIE_SIDES) + 1;
        final int sum = myDie1 + myDie2;
        boolean resolved = false;

        if (myPoint == 0) {
            if (sum == NATURAL_SEVEN || sum == NATURAL_ELEVEN) {
                myBankroll += myBet * PAYOUT_MULTIPLIER;
                myStatusMessage = "Natural " + sum + "! You win $" + myBet * PAYOUT_MULTIPLIER + "!";
                myBet = myBet * PAYOUT_MULTIPLIER;
                myPlayerWins++;
                resolved = true;
            } else if (sum == SNAKE_EYES || sum == ACE_DEUCE || sum == BOXCARS) {
                myStatusMessage = "Craps (" + sum + ")! You lose!";
                myHouseWins++;
                resolved = true;
            } else {
                myPoint = sum;
                myStatusMessage = "Point is set to " + myPoint + ". Roll again!";
            }
        } else {
            if (sum == myPoint) {
                myBankroll += myBet * PAYOUT_MULTIPLIER;
                myStatusMessage = "Hit the point (" + myPoint + ")! You win $"
                    + myBet * PAYOUT_MULTIPLIER + "!";
                myPlayerWins++;
                myBet = myBet * PAYOUT_MULTIPLIER;
                myPoint = 0;
                resolved = true;
            } else if (sum == SEVEN_OUT) {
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

    /**
     * Returns the number of rounds the player has won.
     *
     * @return the player's win count
     */
    public int getPlayerWins() {
        return myPlayerWins;
    }

    /**
     * Returns the number of rounds the house has won.
     *
     * @return the house's win count
     */
    public int getHouseWins() {
        return myHouseWins;
    }

    /**
     * Returns the value of the first die.
     *
     * @return the first die value, or 0 if the dice have not been rolled
     */
    public int getDie1() {
        return myDie1;
    }

    /**
     * Returns the value of the second die.
     *
     * @return the second die value, or 0 if the dice have not been rolled
     */
    public int getDie2() {
        return myDie2;
    }

    /**
     * Returns the current point.
     *
     * @return the point, or 0 if no point is set
     */
    public int getPoint() {
        return myPoint;
    }

    /**
     * Returns the player's current bankroll.
     *
     * @return the bankroll in dollars
     */
    public int getBankroll() {
        return myBankroll;
    }

    /**
     * Returns the current bet amount.
     *
     * @return the bet in dollars
     */
    public int getBet() {
        return myBet;
    }

    /**
     * Returns the message describing the result of the last action.
     *
     * @return the status message
     */
    public String getStatusMessage() {
        return myStatusMessage;
    }

    /**
     * Returns whether the game is over.
     *
     * @return true if the player is bankrupt; false otherwise
     */
    public boolean isGameOver() {
        return myGameOver;
    }

    /**
     * Returns whether a bet is currently in play.
     *
     * @return true if a bet has been placed and not yet resolved
     */
    public boolean isBetPlaced() {
        return myBetPlaced;
    }

    /**
     * Returns whether the player has chosen a starting bankroll.
     *
     * @return true if the bankroll has been set
     */
    public boolean isBankrollSet() {
        return myBankrollSet;
    }

}