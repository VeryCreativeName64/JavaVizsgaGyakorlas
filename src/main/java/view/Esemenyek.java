package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Esemenyek extends JFrame {


    private JTextField txt;
    private JButton btnEredeti, btnHosszuSzo, btnGeneral;

    public Esemenyek() {
        formBeallitasok();
        komponensekBeallitasa();
    }

    private void formBeallitasok() {
        setTitle("Betű keverő");
        setSize(400, 240);


        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                kilepes();
            }
        });

        setLocationRelativeTo(null);

        setLayout(new FlowLayout());
    }

    private void komponensekBeallitasa(){


        btnEredeti = new JButton("Eredeti");
        add(btnEredeti);

        btnHosszuSzo = new JButton("Hosszú szó");
        add(btnHosszuSzo);

        btnGeneral = new JButton("Generál");
        add(btnGeneral);

        txt = new JTextField(15);
        add(txt);
    }


    private void kilepes() {
        String m = "Biztos kilépsz?";
        String c = "KILÉPÉS";
        int t = JOptionPane.YES_NO_OPTION;
        int v = JOptionPane.showConfirmDialog(Esemenyek.this,m,c,t);
        if(v == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
