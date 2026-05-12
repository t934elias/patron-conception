package parser;

public class DebutBaliseOuvrant extends EtatParseur{

    public DebutBaliseOuvrant(PseudoParseurXML parseur)
    {
        super(parseur, "Debut Balise Ouvrant");
    }

    @Override
    public String nextElement(String token)
    {
        String b = parseur.balise;
        if(token == b)
        {
            parseur.setEtat(parseur.baliseO);
        }
        else
        {
            parseur.setEtat(parseur.exterieur);
        }
        return "";
    }
    
}