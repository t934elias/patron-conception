package portillon;

public abstract class EtatPortillon {
    protected Portillon portillon;
    private String intitule;

    public EtatPortillon(Portillon portillon, String intitule) {
        this.portillon = portillon;
        this.intitule = intitule;

    }

    public abstract void pousser();
    public abstract void jeton();
    public String getIntitule()
    {
        return intitule;
    }
}
