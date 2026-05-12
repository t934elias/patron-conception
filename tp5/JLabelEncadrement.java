package tp5;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JLabel;

public class JLabelEncadrement extends JLabel{

    public JLabelEncadrement(String text)
    {
        super(text);
    }

    @Override
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        this.setForeground(Color.BLUE);
    }
    
}