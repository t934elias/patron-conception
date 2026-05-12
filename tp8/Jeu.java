package tp8;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Jeu extends JFrame implements Runnable{
    
    JLabel label;
    JLabel tour;
    private ArrayList<Joueur> joueurs = new ArrayList<>();
    int joueurEnCours = 0;
    
    public Jeu()
    {
        super("Jeu demo multijoueurs");
        this.setPreferredSize(new Dimension(250, 50));
        label = new JLabel("Jeu non demarre");
        tour = new JLabel("C'est le tour du joueur " + (joueurEnCours + 1));
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(label, BorderLayout.CENTER);
        cp.add(tour, BorderLayout.AFTER_LAST_LINE);
        pack();
        setVisible(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void demarrer()
    {
        new Thread(this).start();
    }

    public void ajoutJoueur(Joueur j)
    {
        joueurs.add(j);
    }

    public void actionJoueur(String action)
    {
        this.label.setText(action);
    }

    @Override
    public /*synchronized*/ void run()
    {
        while (true) { 
            System.out.println("C'est le tour du joueur " + (joueurEnCours + 1));
            tour.setText("C'est le tour du joueur " + (joueurEnCours + 1));
            joueurs.get(joueurEnCours).jouerMonTour();
            joueurEnCours++;
            if (joueurEnCours >= joueurs.size())
            {
                joueurEnCours = 0;
            }
        }
    }

    public static void main(String[] args) {
        Jeu jeu = new Jeu();
        jeu.ajoutJoueur(new JoueurConsole("1", jeu));
        jeu.ajoutJoueur(new JoueurConsole("2", jeu));
        jeu.ajoutJoueur(new JoueurGUI("3", jeu));
        jeu.ajoutJoueur(new JoueurGUI("4", jeu));
        jeu.run();
    }
}