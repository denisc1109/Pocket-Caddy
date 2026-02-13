package model;

import java.util.List;

/**
 * Represents a golf club and the history of practise shots recorded for it
 * A club stores an arbitrary number of PracticeShot Objects
 */
public class Club {

    public static final int RECENT_WINDOW = 10;

    /**
     * REQUIRES: type is not a null
     * EFFECTS: Contructs a Club of the given type with no recorded shots
     */
    public Club(ClubType type) {
        // stub
    }

    /**
     * MODIFIES: this
     * EFFECTS: adds the given shot to club's shot history
     */
    public void addShot(PracticeShot shot) {
        // stub
    }

    public List<PracticeShot> getShots() {
        return null; // stub
    }

    public ClubType getType() {
        return null; // stub
    }

    /**
     * EFFECTS: returns the average yards of the most recent RECENT_WINDOWS shots
     * if fewer shots exist, returns the average of all recorded shots
     * returns 0 if there are no recorded shots
     */
    public int getRecentAverageYards() {
        return 0; // stub
    }
}
