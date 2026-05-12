package tp5;

import javax.swing.JButton;
import javax.swing.JLabel;

public class LFStandard implements AbstractFactoryLF{

    public LFStandard()
    {}
    
    @Override
    public JButton createButton(String s)
    {
        return new JButtonStandard(s);
    }

    @Override
    public JLabel createLabel(String text)
    {
        return new JLabelStandard(text);
    }
}