package view;

import interfaces.Component;
import interfaces.Observer;
import interfaces.UpdateStrategy;
import model.Model;

public class View extends Component implements Observer{
    private Model model;
    private UpdateStrategy strategy;
    private Component root;

    public View(Model model, UpdateStrategy strategy, Component root) {
        this.model = model;
        this.strategy = strategy;
        this.root = root;
    }
    public void setRoot(Component rootComponent) {
        this.root = root;
    }

    public void setStrategy(UpdateStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void render() {
        System.out.println("View: Rendering the entire view.");
        if(root != null) 
            root.render();        
    }
    @Override
    public void update() {
        strategy.updateView(this, model);
    }
    

}
