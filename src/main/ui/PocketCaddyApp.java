package ui;

import model.Bag;
import model.Club;
import model.ClubType;
import model.PracticeShot;
import model.Recommendation;
import model.RecommendationEngine;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Console-based user interface for PocketCaddy.
 */
public class PocketCaddyApp {

    private final Scanner input;
    private Bag bag;
    private final RecommendationEngine engine;

    private static final String JSON_STORE = "./data/pocketcaddy.json";

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    /**
     * EFFECTS: runs the PocketCaddy console application
     */
    public PocketCaddyApp() {
        input = new Scanner(System.in);
        bag = new Bag();
        engine = new RecommendationEngine();

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        runApp();
    }

    /**
     * MODIFIES: this
     * EFFECTS: processes user commands until the user chooses to quit
     */
    private void runApp() {
        boolean running = true;

        while (running) {
            displayMenu();
            String command = input.nextLine().trim();
            running = handleCommand(command);
        }

        System.out.println("Goodbye!");
    }

    /**
     * EFFECTS: displays the main menu options
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("PocketCaddy Menu:");
        System.out.println("1 - Record practice shot");
        System.out.println("2 - List clubs and averages");
        System.out.println("3 - View club shot history");
        System.out.println("4 - Recommend club and power");
        System.out.println("5 - Quit");
        System.out.println("6 - Save bag to file");
        System.out.println("7 - Load bag from file");
        System.out.print("Enter choice: ");
    }

    /**
     * MODIFIES: this
     * EFFECTS: reads a command and executes the corresponding action
     */
    private boolean handleCommand(String command) {
        switch (command) {
            case "1":
                doRecordShot();
                break;
            case "2":
                doListClubs();
                break;
            case "3":
                doViewHistory();
                break;
            case "4":
                doRecommend();
                break;
            case "5":
                return false;
            case "6":
                doSave();
                break;
            case "7":
                doLoad();
                break;
            default:
                System.out.println("Invalid choice.");
        }
        return true;
    }

    /**
     * EFFECTS: saves current bag to file
     */
    private void doSave() {
        try {
            jsonWriter.open();
            jsonWriter.write(bag);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads bag from file
    private void doLoad() {
        try {
            bag = jsonReader.read();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    /**
     * MODIFIES: this
     * EFFECTS: records a practice shot for a selected club
     */
    private void doRecordShot() {
        ClubType type = promptClubType();
        int yards = promptPositiveInt("Enter carry distance (yards): ");
        bag.getClub(type).addShot(new PracticeShot(yards));
        System.out.println("Recorded " + yards + " yards for " + type + ".");
    }

    /**
     * EFFECTS: prints all clubs and their recent average yardages
     */
    private void doListClubs() {
        for (Club club : bag.getClubs()) {
            System.out.println(club.getType() + " - avg: " + club.getRecentAverageYards());
        }
    }

    /**
     * EFFECTS: prints the shot history for a selected club
     */
    private void doViewHistory() {
        ClubType type = promptClubType();
        List<PracticeShot> shots = bag.getClub(type).getShots();

        if (shots.isEmpty()) {
            System.out.println("No shots recorded for " + type + ".");
            return;
        }

        System.out.println("Shot history for " + type + ":");
        for (int i = 0; i < shots.size(); i++) {
            System.out.println((i + 1) + ") " + shots.get(i).getYards());
        }
    }

    /**
     * EFFECTS: recommends a club and swing power for a target distance
     */
    private void doRecommend() {
        int target = promptPositiveInt("Enter target distance (yards): ");
        Recommendation rec = engine.recommend(bag, target);

        if (rec == null) {
            System.out.println("No shot data recorded yet. Record some practice shots first.");
            return;
        }

        System.out.println("Recommendation:");
        System.out.println("Club: " + rec.getClubType());
        System.out.println("Power: " + rec.getPowerPercent() + "%");
    }

    /**
     * EFFECTS: prompts user for a club type until a valid one is entered
     */
    private ClubType promptClubType() {
        while (true) {
            System.out.print("Enter club type (example IRON_7, DRIVER, PW): ");
            String raw = input.nextLine().trim().toUpperCase();

            try {
                return ClubType.valueOf(raw);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid club type. Try again.");
            }
        }
    }

    /**
     * EFFECTS: prompts user for a positive integer until valid input is entered
     */
    private int promptPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();

            try {
                int value = Integer.parseInt(raw);
                if (value > 0) {
                    return value;
                }
                System.out.println("Must be > 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}