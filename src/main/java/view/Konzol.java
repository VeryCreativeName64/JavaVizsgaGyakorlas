package view;

import controller.Controller;
import modell.Modell;

import java.util.List;

public class Konzol {
    private Controller controller;
    private String fajnev;

    public Konzol(Controller controller, String fajnev) {
        this.controller = controller;
        this.fajnev = fajnev;
    }

    public void megjelenit(){
        List<Modell>szolista = controller.beolvas(fajnev);
        String peldaszo = "retek";
        char keresett = 'e';
        if(szolista.isEmpty()){
            System.out.println("Nincs megjeleníthető adat");
            return;
        }else {
            System.out.println("1. feladat: fájl beolvasva.");
            System.out.println("2. feladat: szavak száma: "+controller.szavakSzama(szolista));
            System.out.println("3. feladat: leghosszabb szó: "+controller.leghosszabbSzo(szolista));
            System.out.println("4. feladat: A "+peldaszo+ " szóban ennyiszer fordul elő az e betű: "+controller.karakterSzamlalo(peldaszo,keresett));
        }
    }



}
