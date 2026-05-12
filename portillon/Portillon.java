package portillon;

//on ne fait pas les etats en tant que singleton car chaque machine a son propre etat
//par example si il y a 2 portillons, ils peuvent etre dans des etats differents

public class Portillon extends AbstractModelListener{
    private EtatPortillon etat;
    final public EtatPortillon ouvert, ferme;

    public Portillon() {
        ouvert = new Ouvert(this);
        ferme = new Ferme(this);
        etat = ferme;
    }

    public void setEtat(EtatPortillon etat) {
        this.etat = etat;
        this.fireChange();
    }

    public void pousser()
    {
        etat.pousser();
    }

    public void jeton()
    {
        etat.jeton();
    }   

    public String getIntitule()
    {
        return etat.getIntitule();
    }
}
