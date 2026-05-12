package tp9;

import java.util.Scanner;

public class  JoueurConsole extends MaillonJeu{
    private Jeu jeu;
    private String nom;

    public JoueurConsole(String nom, Jeu jeu)
    {
        this.nom = nom;
        this.jeu = jeu;
    }

    @Override
    public void actionPropre(Jeu jeu)
    {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();
        jeu.actionJoueur("(Console) joueur " + nom + " dit: " + s);
    }
}