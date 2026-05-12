package parser;

public class Interieur extends EtatParseur{

    public Interieur(PseudoParseurXML parseur)
    {
        super(parseur, "Interieur");
    }

    @Override
    public String nextElement(String token)
    {
        if(token == "<")
        {
            parseur.setEtat(parseur.debutBF);
        }
        else
        {
            System.out.println(token);
            return token;
        }
        return "";
    }
    
}