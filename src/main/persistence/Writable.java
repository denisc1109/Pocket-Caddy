package persistence;

import org.json.JSONObject;

/**
 * Represents an object that can be converted to JSON
 */
public interface Writable {
    // Effects: Returns this object as a JSON object
    JSONObject toJson();
}
