package tp5;

import javax.swing.JButton;
import javax.swing.JLabel;

public class LFEncadrement implements AbstractFactoryLF{

    public LFEncadrement()
    {}
    
    @Override
    public JButton createButton(String s)
    {
        return new JButtonEncadrement(s);
    }

    @Override
    public JLabel createLabel(String text)
    {
        return new JLabelEncadrement(text);
    } 
    
}