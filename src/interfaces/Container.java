package interfaces;

import java.util.ArrayList;
import java.util.List;

public class Container extends interfaces.Component {
    private List<Component> children;

    public Container() {
        children = new ArrayList<Component>();
    }

    public void add(Component c) {
        children.add(c);
    }

    @Override
    public void render() {
        for (Component c : children) {
            c.render();
        }
    }
}
