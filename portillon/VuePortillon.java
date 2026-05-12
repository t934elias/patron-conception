package portillon;

import javax.swing.*;

public class VuePortillon extends JLabel implements ModelListener{

    private Portillon portillon;

    public VuePortillon(Portillon portillon) {
        super("État : " + portillon.getIntitule());
        this.portillon = portillon;
        portillon.addListener(this);
    }

    @Override
    public void modelUpdated(Object o) {
        this.setText("État : " + portillon.getIntitule());
    }
}