package interfaces;

import model.Model;
import view.View;

public class FullRenderStrategy implements UpdateStrategy {
    @Override
    public void updateView(View v, Model m) {
        System.out.println("FullRenderStrategy: Performing full render of the view.");
        v.render();
    }

}
