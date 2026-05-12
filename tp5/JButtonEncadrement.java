package tp5;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JButton;

public class JButtonEncadrement extends JButton{

    public JButtonEncadrement(String s)
    {
        super(s);
    }

    @Override
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        int w = this.getWidth();
        int h = this.getHeight();
        this.setBackground(Color.BLUE);
        this.setForeground(Color.WHITE);
        g.setColor(Color.BLUE);
        g.drawRect(1, 1, w - 2, h - 2);
    }
    
}