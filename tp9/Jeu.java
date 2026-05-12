package tp9;

import java.awt.*;
import javax.swing.*;

public class Jeu extends JFrame implements Runnable{
    
    JLabel label;
    MaillonJeu tete;
    
    public Jeu()
    {
        super("Jeu demo multijoueurs");
        this.setPreferredSize(new Dimension(250, 50));
        label = new JLabel("Jeu non demarre");
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(label, BorderLayout.CENTER);
        pack();
        setVisible(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void demarrer(MaillonJeu tete)
    {
        this.tete = tete;
        new Thread(this).start();
    }

    public void actionJoueur(String action)
    {
        this.label.setText(action);
    }

    @Override
    public /*synchronized*/ void run()
    {
        while (true) { 
            tete.action(this);
        }
    }
}