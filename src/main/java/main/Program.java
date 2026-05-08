package main;

import controller.Controller;
import view.Esemenyek;
import view.Konzol;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        Controller controller=new Controller();

        Konzol konzol = new Konzol(controller, "src/szavak.txt");

        konzol.megjelenit();

        SwingUtilities.invokeLater(()->{
            new Esemenyek().setVisible(true);
        });
    }

}
