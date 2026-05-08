package controller;

import modell.Modell;

import javax.imageio.IIOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Controller {

    public List<Modell> beolvas(String fajlnev){
        List<Modell> lista = new ArrayList<>();
        try(Scanner sc = new Scanner(new File(fajlnev))){
            while(sc.hasNext()){
                String szo = sc.next();
                lista.add(new Modell(szo));
            }

        }catch (FileNotFoundException e){
            System.err.println("Hiba történt: ("+fajlnev+")");
        }
        return lista;
    }


    public int szavakSzama(List<Modell> lista){
        int db = 0;
        for (int i = 0; i < lista.size(); i++) {
            db++;
        }
        return db;
    }

    public Modell leghosszabbSzo(List<Modell> lista){
        Modell leghosszabb =lista.get(0);
        for (Modell aktualis : lista) {
            if(aktualis.getSzoveg().length()>leghosszabb.getSzoveg().length()){
                leghosszabb = aktualis;
            }
        }
        return leghosszabb;
    }

    public int karakterSzamlalo(String szo, char betu){
        int db = 0;
        for (int i = 0; i < szo.length(); i++) {
            if(szo.charAt(i)==betu){
                db++;
            }
        }
        return db;
    }
}
