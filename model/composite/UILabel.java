package model.composite;

import javax.swing.*;

public class UILabel implements UIComponent {
    private final JComponent comp;

    public UILabel(JComponent comp) {
        this.comp = comp;
    }

    @Override
    public void setEnabled(boolean enabled) {
        comp.setEnabled(enabled);
    }
}
