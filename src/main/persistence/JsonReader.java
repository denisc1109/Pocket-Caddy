package persistence;

import model.Bag;
import java.io.IOException;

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
        return null; // stub
    }
}
