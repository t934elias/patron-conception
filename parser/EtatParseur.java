package parser;

public abstract class EtatParseur {
    protected PseudoParseurXML parseur;
    private String intitule;

    public EtatParseur(PseudoParseurXML parseur, String intitule)
    {
        this.parseur = parseur;
        this.intitule = intitule;
    }

    public abstract String nextElement(String token);

    public String getIntitule()
    {
        return intitule;
    }
}
