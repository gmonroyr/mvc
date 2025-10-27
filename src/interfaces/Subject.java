package interfaces;

import java.util.List;

public abstract  class Subject {
    private List<Observer> observers;

    public Subject() {
        observers = new java.util.ArrayList<Observer>();
    }

    void attach(Observer o){
        observers.add(o);
    };
    void detach(Observer o){
        observers.remove(o);
    };
    protected void notifyObservers(){
        for (Observer o : observers) {
            o.update();
        }
    };
}
