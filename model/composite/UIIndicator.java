package model.composite;

import javax.swing.*;
import java.awt.*;

public class UIIndicator implements UIComponent {
    private final JPanel panel;

    public UIIndicator(JPanel panel) {
        this.panel = panel;
    }

    public void setActive(boolean active) {
        panel.setBackground(active ? Color.YELLOW : Color.LIGHT_GRAY);
    }

    @Override
    public void setEnabled(boolean enabled) {
        panel.setEnabled(enabled);
    }
}
