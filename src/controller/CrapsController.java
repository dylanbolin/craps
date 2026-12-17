/*
 * TCSS 305 - Craps Game
 * Fall 2026
 */
package controller;

import model.CrapsModel;
import view.CrapsView;
import view.SoundPlayer;

/**
 * CrapsController connects the craps model to the view. It listens for user
 * actions, updates the model, plays sounds, and refreshes the view.
 *
 * @author Dylan Bolin
 * @version 16 December 2026
 */
public class CrapsController {

    /** The title of the dialog shown when the player's input is invalid. */
    private static final String INVALID_INPUT_TITLE = "Invalid Input";

    /** The message shown when the starting bankroll is not a positive whole number. */
    private static final String INVALID_BANKROLL_MESSAGE =
        "Please enter a positive whole number for your bankroll.";

    /** The model that holds the game state and rules. */
    private final CrapsModel myModel;

    /** The view that displays the game and receives user input. */
    private final CrapsView myView;

    /**
     * Constructs a controller and registers its listeners on the view.
     *
     * @param theModel the game model
     * @param theView the game view
     */
    public CrapsController(final CrapsModel theModel, final CrapsView theView) {
        myModel = theModel;
        myView = theView;

        myView.addBetListener(e -> handleBet());
        myView.addRollListener(e -> handleRoll());
        myView.addNewGameListener(e -> handleNewGame());
        myView.addExitListener(e -> handleExit());
        myView.addRulesListener(e -> myView.showDialog("Craps Rules",
            """
                Come-Out Roll (First Roll):
                 7 or 11 wins.\s
                 2, 3, or 12 loses.\s
                 Any other number sets the Point.
                
                Point Phase:
                 Roll the Point again to win.
                 Roll a 7 to lose."""));
        myView.addAboutListener(e -> myView.showDialog("About",
            "Craps game v1.0 built with Java Swing (Open JDK 24.0.2) by Dylan Bolin(dylbol07)."));
        myView.addStartListener(e -> handleStart());
        myView.addMuteListener(e -> SoundPlayer.setMuted(myView.isMuteSelected()));
    }

    /**
     * Reads the starting bankroll from the view and starts the game. Shows an
     * error dialog if the input is not a positive whole number.
     */
    private void handleStart() {
        try {
            final int bankroll = myView.getBankrollInput();
            if (bankroll <= 0) {
                myView.showDialog(INVALID_INPUT_TITLE, INVALID_BANKROLL_MESSAGE);
                return;
            }
            myModel.setBankroll(bankroll);
            syncView();
        } catch (NumberFormatException e) {
            myView.showDialog(INVALID_INPUT_TITLE, INVALID_BANKROLL_MESSAGE);
        }
    }

    /**
     * Exits the application if the player confirms.
     */
    private void handleExit() {
        if (myView.confirmExit()) {
            System.exit(0);
        }
    }

    /**
     * Reads the bet from the view and places it in the model. Shows an error
     * dialog if the bet is not a number or is not allowed.
     */
    private void handleBet() {
        try {
            final int bet = myView.getBetInput();
            if (!myModel.placeBet(bet)) {
                myView.showDialog("Invalid Bet",
                    "Enter a bet between $1 and your current bankroll.");
                return;
            }
            syncView();
        } catch (NumberFormatException e) {
            myView.showDialog(INVALID_INPUT_TITLE,
                "Please enter a positive whole number for your bet.");
        }
    }

    /**
     * Rolls the dice in the model, plays the sound that matches the outcome,
     * and refreshes the view.
     */
    private void handleRoll() {
        final int playerWinsBefore = myModel.getPlayerWins();
        final int houseWinsBefore = myModel.getHouseWins();

        myModel.rollDice();

        if (myModel.isGameOver()) {
            SoundPlayer.play(SoundPlayer.Sound.BANKRUPT);
        } else if (myModel.getPlayerWins() > playerWinsBefore) {
            SoundPlayer.play(SoundPlayer.Sound.WIN);
        } else if (myModel.getHouseWins() > houseWinsBefore) {
            SoundPlayer.play(SoundPlayer.Sound.LOSE);
        } else {
            SoundPlayer.play(SoundPlayer.Sound.ROLL);
        }
        syncView();
    }

    /**
     * Resets the model for a new game and refreshes the view.
     */
    private void handleNewGame() {
        myModel.resetGame();
        syncView();
    }

    /**
     * Copies the current model state into the view.
     */
    private void syncView() {
        myView.updateView(
            myModel.getPlayerWins(), myModel.getHouseWins(), myModel.getDie1(),
            myModel.getDie2(), myModel.getPoint(), myModel.getBankroll(),
            myModel.getBet(), myModel.getStatusMessage(), myModel.isGameOver(),
            myModel.isBankrollSet(), myModel.isBetPlaced()
        );
    }

}