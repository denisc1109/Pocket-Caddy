package persistence;

import model.Bag;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import model.Club;
import model.ClubType;
import model.PracticeShot;
import org.json.JSONArray;
import org.json.JSONObject;

import model.Event;
import model.EventLog;

/**
 * Represents a reader that reads workroom from JSON data stored in file
 */
public class JsonReader {

    private String source;

    /**
     * EFFECTS: constructs reader to read from the source file
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /**
     * EFFECTS: reads Bag from file and returns it;
     * throws IOException if an error occurs reading data
     */
    public Bag read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        Bag bag = parseBag(jsonObject);
        EventLog.getInstance().logEvent(new Event("Loaded bag from file."));
        return bag;
    }

    // EFFECTS: parses Bag from JSON object and returns it
    private Bag parseBag(JSONObject jsonObject) {
        Bag bag = new Bag();
        addClubs(bag, jsonObject);
        return bag;
    }

    /**
     * MODIFIES: bag
     * EFFECTS: parses clubs from JSON object and adds shot histories to bag
     */
    private void addClubs(Bag bag, JSONObject jsonObject) {
        JSONArray clubsArray = jsonObject.getJSONArray("clubs");
        for (Object json : clubsArray) {
            JSONObject nextClub = (JSONObject) json;
            addClub(bag, nextClub);
        }
    }

    /**
     * MODIFIES: bag
     * EFFECTS: parses a club from JSON object and adds its shots to the
     * corresponding club in bag
     */
    private void addClub(Bag bag, JSONObject jsonObject) {
        ClubType type = ClubType.valueOf(jsonObject.getString("type"));
        Club club = bag.getClub(type);

        JSONArray shotsArray = jsonObject.getJSONArray("shots");
        for (Object json : shotsArray) {
            int yards = (int) json;
            club.addShot(new PracticeShot(yards));
        }
    }

    // EFFECTS: reads source file as a string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contenBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contenBuilder.append(s));
        }

        return contenBuilder.toString();
    }
}
