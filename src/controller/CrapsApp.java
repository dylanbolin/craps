/*
 * TCSS 305 - Craps Game
 * Fall 2026
 */
package controller;

import javax.swing.SwingUtilities;

import model.CrapsModel;
import view.CrapsView;
import view.SoundPlayer;

/**
 * CrapsApp is the entry point of the craps game. It loads the sounds and
 * creates the model, view, and controller on the Swing event thread.
 *
 * @author Dylan Bolin
 * @version 16 December 2026
 */
public class CrapsApp {

    /**
     * Starts the craps game.
     *
     * @param args the command line arguments (not used)
     */
    public static void main(final String[] args) {
        SwingUtilities.invokeLater(() -> {
            SoundPlayer.preload();
            final CrapsModel model = new CrapsModel();
            final CrapsView view = new CrapsView();
            new CrapsController(model, view);
            view.setVisible(true);
        });
    }
}