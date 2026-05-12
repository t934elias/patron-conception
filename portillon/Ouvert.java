package portillon;

public class Ouvert extends EtatPortillon{
    
    public Ouvert(Portillon portillon) {
        super(portillon, "Deverouille");
    }

    @Override
    public void pousser() {
        portillon.setEtat(portillon.ferme);
    }

    @Override
    public void jeton() {
    }

    // @Override
    // public String getIntitule() {
    //     return "Deverouille";
    // }
}
