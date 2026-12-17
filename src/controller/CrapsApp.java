package controller;

import javax.swing.SwingUtilities;
import model.CrapsModel;
import view.CrapsView;
import view.SoundPlayer;

public class CrapsApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SoundPlayer.preload();
            CrapsModel model = new CrapsModel();
            CrapsView view = new CrapsView();
            new CrapsController(model, view);
            view.setVisible(true);
        });
    }
}