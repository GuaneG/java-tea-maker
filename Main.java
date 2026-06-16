
import controller.TeaMakerController;
import model.TeaMakerModel;
import view.TeaMakerView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TeaMakerModel model = new TeaMakerModel();
            TeaMakerView view = new TeaMakerView();
            new TeaMakerController(model, view);
            view.setVisible(true);
        });
    }
}
