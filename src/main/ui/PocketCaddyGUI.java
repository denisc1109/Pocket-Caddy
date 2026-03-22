package ui;

import javax.swing.*;
import java.awt.*;
import model.ClubType;

/**
 * Represents the main Gui window for PocketCady
 */
public class PocketCaddyGUI extends JFrame {

    private JList<ClubType> clubList;
    private JTextArea outputArea;

    private JTextField distanceField;
    private JButton viewHistoryButton;
    private JButton recommendButton;
    private JButton saveButton;
    private JButton loadButton;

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

        initializeOutputArea();
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        initializeControls();
        add(createControlPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    // EFFECTS: club list w/ club types to use in the Jscroll
    private void initializeClubList() {
        clubList = new JList<>(ClubType.values());
        clubList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    // EFFECTS: initailize outpit area
    private void initializeOutputArea() {
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setText("PocketCaddy ready");
    }

    // EFFECTS: initialize buttons
    private void initializeControls() {
        distanceField = new JTextField(8);

        viewHistoryButton = new JButton("View History");
        recommendButton = new JButton("Reccomend");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");
    }

    // EFFECTS: creates and return control panel
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();

        panel.add(new JLabel("Distance:"));
        panel.add(distanceField);
        panel.add(viewHistoryButton);
        panel.add(recommendButton);
        panel.add(saveButton);
        panel.add(loadButton);

        return panel;
    }
}
