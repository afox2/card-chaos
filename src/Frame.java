//import java.awt.Toolkit;
import javax.swing.JFrame;

public class Frame extends JFrame {
    Frame() {
        this.add(new Panel());
        this.setTitle("window title");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        this.setUndecorated(false);
        this.setVisible(true);
        this.pack();
    }
}
