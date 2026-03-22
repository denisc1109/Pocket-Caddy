package ui;

import javax.swing.JFrame;

/**
 * Represents the main Gui window for PocketCady
 */
public class PocketCaddyGUI extends JFrame {

    /*
     * EFFECTS: constructs main pocketcaddy GUI window
     */
    public PocketCaddyGUI() {
        super("PocketCaddy");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
