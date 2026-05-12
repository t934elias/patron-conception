package parser;
import java.awt.*;
import javax.swing.*;
// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.io.IOException;
// import java.io.StreamTokenizer;

public class ParseurGUI extends JFrame{
    private PseudoParseurXML parseur;
    private VueParseur vue;
    private VueEtat vue2;
    // private VueEtat vue2;

    public ParseurGUI(PseudoParseurXML p) {
        this.parseur = p;
        this.vue = new VueParseur(parseur);

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(1,1));
        cp.add(vue);
        // cp.add(vue2);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Pseudo Parser XML");
        this.setPreferredSize(new Dimension(400, 200));
        this.pack();
        this.setVisible(true);

    }

    public ParseurGUI(PseudoParseurXML p, VueEtat v) {
        this.parseur = p;
        this.vue2 = v;

        Container cp = this.getContentPane();
        cp.setLayout(new GridLayout(1,1));
        cp.add(vue2);
        // cp.add(vue2);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Pseudo Parser XML");
        this.setPreferredSize(new Dimension(400, 200));
        this.pack();
        this.setVisible(true);

    }

    public static void main(String [] args){

        PseudoParseurXML parseur = new PseudoParseurXML("tag");
        VueEtat vue = new VueEtat(parseur);

        new ParseurGUI(parseur);
        new ParseurGUI(parseur, vue);  // GUI updates automatically via VueParseur

        // Simulated XML tokens to test the parser
        String[] testTokens = {"<start>", "<", "tags", "<", "tag", ">", "content", "</tag>", "<", "drf", "<", "/", "tag", ">", "</start>"};

        for (String token : testTokens) {
            // System.out.println("Processing token: " + token);
            parseur.nextElement(token);

            try {
                Thread.sleep(1000);  // Simulate real-time updates
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
      }
}


//to run type in terminal java ParseurGUI.java
// or use the run above the main