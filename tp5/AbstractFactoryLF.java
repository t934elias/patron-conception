package tp5;

import javax.swing.JButton;
import javax.swing.JLabel;

public interface AbstractFactoryLF{
    JButton createButton(String s);
    JLabel createLabel(String text);
}