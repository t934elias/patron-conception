package parser;

public class DebutBaliseFermant extends EtatParseur{

    public DebutBaliseFermant(PseudoParseurXML parseur)
    {
        super(parseur, "Debut Balise Fermant");
    }

    @Override
    public String nextElement(String token)
    {
        // String b = parseur.balise;
        if(token == "/")
        {
            parseur.setEtat(parseur.slash);
        }
        else
        {
            parseur.setEtat(parseur.interieur);
            System.out.println("<" + token);
            return "<" + token;
        }
        return "";
    }
    
}