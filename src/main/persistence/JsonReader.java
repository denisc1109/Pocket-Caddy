package persistence;

import model.Bag;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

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
        return null;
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
