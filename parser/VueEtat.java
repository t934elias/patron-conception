package parser;
import javax.swing.*;

public class VueEtat extends JLabel implements ModelListener{

    private PseudoParseurXML parseur;

    public VueEtat(PseudoParseurXML parseur) {
        // super("État : " + parseur.getIntitule());
        super("\nEtat: " + parseur.getIntitule());
        this.parseur = parseur;
        parseur.addListener(this);
    }

    @Override
    public void modelUpdated(Object o) {
        // this.setText("État : " + parseur.getIntitule());
        this.setText("\nEtat: " + parseur.getIntitule());
    }
}