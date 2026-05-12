package portillon;

public class Ferme extends EtatPortillon {

    public Ferme(Portillon portillon) {
        super(portillon, "Verouille");
    }

    @Override
    public void pousser() {
    }

    @Override
    public void jeton() {
        portillon.setEtat(portillon.ouvert);
    }

    //si on fait la methode en abstract dans EtatPortillon on doit l'implimente ici
    // @Override
    // public String getIntitule() {
    //     return "Verouille";
    // }
    
}
