package tp8;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class  JoueurGUI extends JFrame implements Joueur, ActionListener{

    private String nom;
    private final Jeu jeu;
    private boolean cestMonTour = false;
    private JButton bOui, bNon;
    private static int rang = 0;
    private final static int DIM=200;

    public JoueurGUI(String nom, Jeu jeu)
    {
        super(nom);
        this.nom = nom;
        this.jeu = jeu;
        this.setBounds(rang*DIM, 100, rang*DIM+DIM, 100);
        this.setPreferredSize(new Dimension(DIM,80));
        rang++;
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        bOui = new JButton("oui");
        bOui.addActionListener(this);
        bNon = new JButton("non");
        bNon.addActionListener(this);
        cp.add(bOui, BorderLayout.LINE_START);
        cp.add(bNon, BorderLayout.LINE_END);
        pack();
        setVisible(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        // System.out.println("dans action performed: ");
        if(!cestMonTour)
        {
            return;
        }
        if(e.getSource() == bOui)
        {
            jeu.actionJoueur("(Graphique) joueur " + nom + " dit oui");
        }
        if(e.getSource() == bNon)
        {
            jeu.actionJoueur("(Graphique) joueur " + nom + " dit non");
        }
        this.cestMonTour = false;
        synchronized (jeu) {
            jeu.notifyAll();
        }
    }

    @Override
    public void jouerMonTour()
    {
        this.cestMonTour = true;
        synchronized (jeu) {
            try
            {
                jeu.wait();
            }catch (InterruptedException ex){
                ex.printStackTrace();
            }
        }
    }
    
}