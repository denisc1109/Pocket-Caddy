package ui;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Splash screen shown ebfore launch
 */
public class SplashScreen extends JFrame {

    /**
     * EFFECTS: constructs and displays the splash screen
     */
    public SplashScreen() {
        setUndecorated(true);
        setBackground(new java.awt.Color(0, 0, 0, 0));

        JLabel label = new JLabel(new ImageIcon("src/main/ui/golf.png"));
        add(label);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}