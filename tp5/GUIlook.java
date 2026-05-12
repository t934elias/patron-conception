package tp5;

import java.awt.Container;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GUIlook extends JFrame{

    private AbstractFactoryLF aFactory;
    private JButton btnJeton;
    private JButton btnJeton2;
    private JLabel lbJeton;
    private int choix;

    public GUIlook(AbstractFactoryLF aFactory, int choix)
    {
        this.btnJeton = aFactory.createButton("Standard");
        this.btnJeton2 = aFactory.createButton("Encadrement");
        this.lbJeton = aFactory.createLabel("Choix");
        this.aFactory = aFactory;
        this.choix = choix;

        btnJeton2.addActionListener(e -> 
        {
            System.out.println("choix = 1");
            updateChoice(1);
        });
        btnJeton.addActionListener(e ->
        {
            System.out.println("choix = 0");
            updateChoice(0);
        });

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(1,3));
        cp.add(btnJeton2);
        cp.add(lbJeton);
        cp.add(btnJeton);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);
        this.pack();
        this.setVisible(true);
    }

    private void updateChoice(int newChoice) {
        if (this.choix != newChoice) {
            this.choix = newChoice;
            this.dispose(); // Close current window
            if (choix == 0) {
                new GUIlook(new LFStandard(), choix);
            } else {
                new GUIlook(new LFEncadrement(), choix);
            }
        }
    }

    public static void main(String [] args){

        GUIlook g = new GUIlook(new LFStandard(), 0);

        // new GUIlook(new LFEncadrement());
        // new GUIlook(new LFStandard());
     }
}