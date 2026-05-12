package tp9;

public class Main{
    public static void main(String[] args) {

        Jeu jeu = new Jeu();
        MaillonJeu maillon1 = new JoueurConsole("1", jeu);
        MaillonJeu pause1 = new Pause();
        MaillonJeu maillon2 = new JoueurConsole("2", jeu);
        MaillonJeu pause2 = new Pause();
        MaillonJeu maillon3 = new JoueurGUI("3", jeu);
        maillon1.setSuivant(pause1);
        pause1.setSuivant(maillon2);
        maillon2.setSuivant(pause2);
        pause2.setSuivant(maillon3);
        jeu.demarrer(maillon1);
    }
}