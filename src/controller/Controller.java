package controller;

import java.util.Scanner;

import model.Model;

public class Controller {
    private Model model;

    public Controller(Model model) {
        this.model = model;
    }

    public void start(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Nuevo mensaje )o 'exit' para salir: ");
            String input = sc.nextLine();
            if(input.equals("exit")) break;
            model.setData(input);
        }
        sc.close();
    }
}
