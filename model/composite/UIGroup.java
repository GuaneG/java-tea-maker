package model.composite;

import java.util.ArrayList;
import java.util.List;

public class UIGroup implements UIComponent {
    private final List<UIComponent> children = new ArrayList<>();

    public UIGroup add(UIComponent c) {
        children.add(c);
        return this;
    }

    @Override
    public void setEnabled(boolean enabled) {
        for (UIComponent c : children) c.setEnabled(enabled);
    }
}
