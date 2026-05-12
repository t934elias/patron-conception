package parser;

public class PseudoParseurXML extends AbstractModelListener{
    private EtatParseur etat;
    public String balise;
    public String token;
    final public EtatParseur exterieur, debutBO, baliseO, interieur, slash, debutBF, baliseF;

    public PseudoParseurXML(String balise)
    {
        this.balise = balise;
        exterieur = new Exterieur(this);
        debutBO = new DebutBaliseOuvrant(this);
        baliseO = new BaliseOuvrant(this);
        interieur = new Interieur(this);
        slash = new Slash(this);
        debutBF = new DebutBaliseFermant(this);
        baliseF = new BaliseFermant(this);
        etat = exterieur;
        token = "";
    }

    public void setEtat(EtatParseur etat) {
        this.etat = etat;
        this.fireChange();
    }

    public void nextElement(String token)
    {
        this.token += (" " + etat.nextElement(token) );
    }

    public String getIntitule()
    {
        return etat.getIntitule();
    }
}
