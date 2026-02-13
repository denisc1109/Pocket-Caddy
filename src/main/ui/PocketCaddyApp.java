package ui;

import model.Bag;
import model.Club;
import model.ClubType;
import model.PracticeShot;
import model.Recommendation;
import model.RecommendationEngine;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based user interface for PocketCaddy.
 */
public class PocketCaddyApp {

    private final Scanner input;
    private final Bag bag;
    private final RecommendationEngine engine;

    /**
     * EFFECTS: runs the PocketCaddy console application
     */
    public PocketCaddyApp() {
        input = new Scanner(System.in);
        bag = new Bag();
        engine = new RecommendationEngine();
        runApp();
    }

    /**
     * MODIFIES: this
     * EFFECTS: processes user commands until the user chooses to quit
     */
    private void runApp() {
        // stub
    }

    /**
     * EFFECTS: displays the main menu options
     */
    private void displayMenu() {
        // stub
    }

    /**
     * MODIFIES: this
     * EFFECTS: reads a command and executes the corresponding action
     */
    private void handleCommand(String command) {
        // stub
    }

    /**
     * MODIFIES: this
     * EFFECTS: records a practice shot for a selected club
     */
    private void doRecordShot() {
        // stub
    }

    /**
     * EFFECTS: prints all clubs and their recent average yardages
     */
    private void doListClubs() {
        // stub
    }

    /**
     * EFFECTS: prints the shot history for a selected club
     */
    private void doViewHistory() {
        // stub
    }

    /**
     * EFFECTS: recommends a club and swing power for a target distance
     */
    private void doRecommend() {
        // stub
    }
}