import controller.CrapsController;
import javax.swing.SwingUtilities;
import model.CrapsModel;
import view.CrapsView;

public class CrapsApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CrapsModel model = new CrapsModel();
            CrapsView view = new CrapsView();
            new CrapsController(model, view);
            view.setVisible(true);
        });
    }
}