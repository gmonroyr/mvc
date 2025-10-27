package model;

public class Model extends interfaces.Subject {
    private String data;

    public Model() {
        this.data = "";
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
        notifyObservers();
    }

}
