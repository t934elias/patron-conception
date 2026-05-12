package parser;
import javax.swing.*;

public class VueParseur extends JLabel implements ModelListener{

    private PseudoParseurXML parseur;

    public VueParseur(PseudoParseurXML parseur) {
        super("État : " + parseur.getIntitule());
        // super("token : " + parseur.token ); //+ "\nEtat: " + parseur.getIntitule());
        this.parseur = parseur;
        parseur.addListener(this);
    }

    @Override
    public void modelUpdated(Object o) {
        // this.setText("État : " + parseur.getIntitule());
        this.setText("token : " + parseur.token);// + "\nEtat: " + parseur.getIntitule());
        // this.setText("<html>État : " + parseur.getIntitule() + "<br>Token : " + parseur.token + "</html>");
        // this.setText("<html>État : " + parseur.getIntitule() + "Token : " + parseur.token + "</html>");
    }
}