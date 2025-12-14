package za.ac.tut.ul;

import javax.swing.JFrame;
import static javax.swing.JFrame.setDefaultLookAndFeelDecorated;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author Mpho M
 */
public class BasicCredentials extends JFrame{
    
    public BasicCredentials(){
        setTitle("Mpho Maake");
        setSize(500,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setDefaultLookAndFeelDecorated(true);
    }
}
 