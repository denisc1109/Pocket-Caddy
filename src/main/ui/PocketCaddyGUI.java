package ui;

import javax.swing.*;
import java.awt.*;
import model.ClubType;

/**
 * Represents the main Gui window for PocketCady
 */
public class PocketCaddyGUI extends JFrame {

    private JList<ClubType> clubList;

    /*
     * EFFECTS: constructs main pocketcaddy GUI window
     */
    public PocketCaddyGUI() {
        super("PocketCaddy");

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeClubList();

        setLayout(new BorderLayout());
        add(new JScrollPane(clubList), BorderLayout.WEST);

        setVisible(true);
    }

    // EFFECTS: club list w/ club types to use in the Jscroll
    private void initializeClubList() {
        clubList = new JList<>(ClubType.values());
        clubList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
}
