package parser;

public class BaliseOuvrant extends EtatParseur{

    public BaliseOuvrant(PseudoParseurXML parseur)
    {
        super(parseur, "Balise Ouvrant");
    }

    @Override
    public String nextElement(String token)
    {
        // String b = parseur.balise;
        if(token == ">")
        {
            parseur.setEtat(parseur.interieur);
        }
        else
        {
            parseur.setEtat(parseur.exterieur);
        }
        return "";
    }
    
}