package parser;

public class Exterieur extends EtatParseur{

    public Exterieur(PseudoParseurXML parseur)
    {
        super(parseur, "Exterieur");
    }

    @Override
    public String nextElement(String token)
    {
        if("<".equals(token))
        {
            parseur.setEtat(parseur.debutBO);
        }
        else
        {
            // System.out.println(token);
        }
        return "";
    }
}
