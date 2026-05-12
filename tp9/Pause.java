package tp9;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Pause extends MaillonJeu{

    private JFrame jf;

    public Pause()
    {
        super();
        jf = new JFrame("");
        jf.setBounds(100, 400, 200, 200);
        jf.setPreferredSize(new Dimension(200, 200));
        Container cp = jf.getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(new JLabel("Pause de 5 sec"));
        jf.pack();
        jf.setVisible(false);
    }

   @Override
   public void actionPropre(Jeu jeu)
   {
    jf.setVisible(true);
    try {
        Thread.sleep(5000);
    } catch (InterruptedException e) {
        Logger.getLogger(Pause.class.getName()).log(Level.SEVERE, null,e);
    }
    jf.setVisible(false);
   }
}