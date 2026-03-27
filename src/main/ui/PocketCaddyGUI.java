package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import model.Bag;
import model.ClubType;
import model.RecommendationEngine;
import persistence.JsonReader;
import persistence.JsonWriter;

import model.Bag;
import model.PracticeShot;
import model.Recommendation;
import model.ClubType;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.Event;
import model.EventLog;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Represents the main Gui window for PocketCady
 */
public class PocketCaddyGUI extends JFrame implements ActionListener {

    private JList<ClubType> clubList;
    private JTextArea outputArea;

    private JTextField distanceField;
    private JButton viewHistoryButton;
    private JButton recommendButton;
    private JButton saveButton;
    private JButton loadButton;

    private Bag bag;
    private RecommendationEngine engine;
    private static final String JSON_STORE = "./data/pocketcaddy.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JTextField shotField;
    private JButton addShotButton;

    /*
     * EFFECTS: constructs main pocketcaddy GUI window
     */
    public PocketCaddyGUI() {
        super("PocketCaddy");

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        bag = new Bag();
        engine = new RecommendationEngine();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        bag = new Bag();
        engine = new RecommendationEngine();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        initializeClubList();

        setLayout(new BorderLayout());
        add(new JScrollPane(clubList), BorderLayout.WEST);

        initializeOutputArea();
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        initializeControls();
        add(createControlPanel(), BorderLayout.SOUTH);

        viewHistoryButton.addActionListener(this);
        recommendButton.addActionListener(this);
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
            }
        });

        setVisible(true);
    }

    // EFFECTS: prints all logged events to console
    private void printEventLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
            System.out.println();
        }
    }

    // EFFECTS: club list w/ club types to use in the Jscroll
    private void initializeClubList() {
        clubList = new JList<>(ClubType.values());
        clubList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        shotField = new JTextField(8);
        addShotButton = new JButton("Add Shot");
        addShotButton.addActionListener(this);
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
        JPanel panel = new JPanel(new GridLayout(2, 1));

        JPanel row1 = new JPanel();
        row1.add(new JLabel("Shot Yards:"));
        row1.add(shotField);
        row1.add(addShotButton);

        JPanel row2 = new JPanel();
        row2.add(new JLabel("Distance:"));
        row2.add(distanceField);
        row2.add(viewHistoryButton);
        row2.add(recommendButton);
        row2.add(saveButton);
        row2.add(loadButton);

        panel.add(row1);
        panel.add(row2);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == addShotButton) {
            doAddShot();
        } else if (source == viewHistoryButton) {
            doViewHistory();
        } else if (source == recommendButton) {
            doRecommend();
        } else if (source == saveButton) {
            doSave();
        } else if (source == loadButton) {
            doLoad();
        }
    }

    /// EFFECTS: display shot history for club
    private void doViewHistory() {
        ClubType selected = clubList.getSelectedValue();

        if (selected == null) {
            outputArea.setText("Please select a club");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Shot history for ").append(selected).append(":\n");

        if (bag.getClub(selected).getShots().isEmpty()) {
            sb.append("No shots recorded.");
        } else {
            for (PracticeShot shot : bag.getClub(selected).getShots()) {
                sb.append(shot.getYards()).append(" yards\n");
            }
        }

        outputArea.setText(sb.toString());
    }

    // EFFECTS: displays recommendation for entered distance
    private void doRecommend() {
        try {
            int distance = Integer.parseInt(distanceField.getText());
            Recommendation recommendation = engine.recommend(bag, distance);

            if (recommendation == null) {
                outputArea.setText("No recommendation available. Record some shots first.");
                return;
            }

            outputArea.setText("Recommended club: " + recommendation.getClubType()
                    + "\nSuggested power: " + recommendation.getPowerPercent() + "%");
        } catch (NumberFormatException e) {
            outputArea.setText("Please enter a valid whole number distance.");
        }
    }

    // EFFECTS: saves bag to file and displays result
    private void doSave() {
        try {
            jsonWriter.open();
            jsonWriter.write(bag);
            jsonWriter.close();
            outputArea.setText("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            outputArea.setText("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads bag from file and displays result
    private void doLoad() {
        try {
            bag = jsonReader.read();
            outputArea.setText("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            outputArea.setText("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a practice shot to the selected club
    private void doAddShot() {
        ClubType selected = clubList.getSelectedValue();

        if (selected == null) {
            outputArea.setText("Please select a club.");
            return;
        }

        try {
            int yards = Integer.parseInt(shotField.getText());
            bag.getClub(selected).addShot(new PracticeShot(yards));
            outputArea.setText("Added " + yards + " yard shot to " + selected + ".");
        } catch (NumberFormatException e) {
            outputArea.setText("Please enter a valid whole number for shot yards.");
        }
    }
}
