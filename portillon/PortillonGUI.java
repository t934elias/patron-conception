package portillon;

import javax.swing.*;
import java.awt.*;

public class PortillonGUI extends JFrame {

    private Portillon portillon;
    private VuePortillon vue;
    private JButton btnPousser, btnJeton;

    public PortillonGUI(Portillon p) {
        this.portillon = p;
        this.vue = new VuePortillon(portillon);

        this.btnPousser = new JButton("Pousser");
        this.btnJeton = new JButton("Jeton");

        btnPousser.addActionListener(e -> portillon.pousser());
        btnJeton.addActionListener(e -> portillon.jeton());

        // this.setLayout(new BorderLayout());
        // this.add(vue, BorderLayout.CENTER);

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(1,3));
        cp.add(btnPousser);
        cp.add(vue);
        cp.add(btnJeton);
        

        // cp.add(cp, BorderLayout.SOUTH);

        // this.setTitle("Portillon");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // this.setSize(300, 150);
        this.pack();
        this.setVisible(true);

    }

    public static void main(String [] args){
        Portillon portillon = new Portillon();
        // PortillonGUI p = new PortillonGUI(portillon);
        new PortillonGUI(portillon);
        
     }
}