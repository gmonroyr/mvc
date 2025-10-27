package interfaces;

import model.Model;
import view.View;

public class PartialRenderStrategy implements UpdateStrategy {
    @Override
    public void updateView(View v, Model m) {
        System.out.println("PartialRenderStrategy: Performing partial render of the view.");        
        System.out.println(m.getData());
    }

}
