package controller;

import model.CrapsModel;
import view.CrapsView;
import view.SoundPlayer;

public class CrapsController {
    private final CrapsModel model;
    private final CrapsView crapsView;

    public CrapsController(CrapsModel theModel, CrapsView theView) {
        model = theModel;
        crapsView = theView;

        crapsView.addBetListener(e -> handleBet());
        crapsView.addRollListener(e -> handleRoll());
        crapsView.addNewGameListener(e -> handleNewGame());
        crapsView.addExitListener(e -> handleExit());
        crapsView.addRulesListener(e -> crapsView.showDialog("Craps Rules",
            """
                Come-Out Roll (First Roll):
                 7 or 11 wins.\s
                 2, 3, or 12 loses.\s
                 Any other number sets the Point.
                
                Point Phase:
                 Roll the Point again to win.
                 Roll a 7 to lose."""));
        crapsView.addAboutListener(e -> crapsView.showDialog("About",
            "Craps game v1.0 built with Java Swing (Open JDK 24.0.2) by Dylan Bolin(dylbol07)."));
        crapsView.addStartListener(e -> handleStart());
        crapsView.addMuteListener(e -> SoundPlayer.setMuted(crapsView.isMuteSelected()));
    }

    private void handleStart() {
        try {
            int bankroll = crapsView.getBankrollInput();
            if (bankroll <= 0) {
                crapsView.showDialog("Invalid Input",
                    "Please enter a positive whole number for your bankroll.");
                return;
            }
            model.setBankroll(bankroll);
            syncView();
        } catch (NumberFormatException e) {
            crapsView.showDialog("Invalid Input", "Please enter a positive whole number for your bankroll.");
        }
    }

    private void handleExit() {
        if (crapsView.confirmExit()) {
            System.exit(0);
        }
    }

    private void handleBet() {
        try {
            int bet = crapsView.getBetInput();
            if (!model.placeBet(bet)) {
                crapsView.showDialog("Invalid Bet",
                    "Enter a bet between $1 and your current bankroll.");
                return;
            }
            syncView();
        } catch (NumberFormatException e) {
            crapsView.showDialog("Invalid Input",
                "Please enter a positive whole number for your bet.");
        }
    }

    private void handleRoll() {
        int playerWinsBefore = model.getPlayerWins();
        int houseWinsBefore = model.getHouseWins();

        model.rollDice();

        if (model.isGameOver()) {
            SoundPlayer.play(SoundPlayer.Sound.BANKRUPT);
        } else if (model.getPlayerWins() > playerWinsBefore) {
            SoundPlayer.play(SoundPlayer.Sound.WIN);
        } else if (model.getHouseWins() > houseWinsBefore) {
            SoundPlayer.play(SoundPlayer.Sound.LOSE);
        } else {
            SoundPlayer.play(SoundPlayer.Sound.ROLL);
        }
        syncView();
    }

    private void handleNewGame() {
        model.resetGame();
        syncView();
    }

    private void syncView() {
        crapsView.updateView(
            model.getPlayerWins(), model.getHouseWins(), model.getDie1(),
            model.getDie2(), model.getPoint(), model.getBankroll(),
            model.getBet(), model.getStatusMessage(), model.isGameOver(),
            model.isBankrollSet(), model.isBetPlaced()
        );
    }

}
