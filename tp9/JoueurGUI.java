package tp9;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class  JoueurGUI extends MaillonJeu implements ActionListener{

    private String nom;
    private final Jeu jeu;
    private boolean cestMonTour = false;
    private JButton bOui, bNon;
    private static int rang = 0;
    private final static int DIM=200;
    private JFrame jf;

    public JoueurGUI(String nom, Jeu jeu)
    {
        jf = new JFrame(nom);
        this.nom = nom;
        this.jeu = jeu;
        jf.setBounds(rang*DIM, 100, rang*DIM+DIM, 100);
        jf.setPreferredSize(new Dimension(DIM,80));
        rang++;
        Container cp = jf.getContentPane();
        cp.setLayout(new BorderLayout());
        bOui = new JButton("oui");
        bOui.addActionListener(this);
        bNon = new JButton("non");
        bNon.addActionListener(this);
        cp.add(bOui, BorderLayout.LINE_START);
        cp.add(bNon, BorderLayout.LINE_END);
        jf.pack();
        jf.setVisible(true);
        jf.setDefaultCloseOperation(EXIT_ON_CLOSE);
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
    public void actionPropre(Jeu jeu)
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