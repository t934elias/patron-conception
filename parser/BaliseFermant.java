package parser;

public class BaliseFermant extends EtatParseur{

    public BaliseFermant(PseudoParseurXML parseur)
    {
        super(parseur, "Balise Fermant");
    }

    @Override
    public String nextElement(String token)
    {
        String b = parseur.balise;
        if(">".equals(token))
        {
            parseur.setEtat(parseur.exterieur);
        }
        else
        {
            parseur.setEtat(parseur.interieur);
            System.out.println("</" + b + token);
            return "</" + b + token;
        }
        return "";
    }
    
}