package view;

import controller.Controller;

public class Main {
    
    public static void main(String[] args) {
        try {
            Controller controle = new Controller();
            controle.teste();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
