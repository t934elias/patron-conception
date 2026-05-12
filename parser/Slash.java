package parser;

public class Slash extends EtatParseur{

    public Slash(PseudoParseurXML parseur)
    {
        super(parseur, "Slash");
    }

    @Override
    public String nextElement(String token)
    {
        String b = parseur.balise;
        if(b.equals(token))
        {
            parseur.setEtat(parseur.baliseF);
        }
        else
        {
            parseur.setEtat(parseur.interieur);
            System.out.println("</" + token);
            return "</" + token;
        }
        return "";
    }
    
}
