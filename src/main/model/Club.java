package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a golf club and the history of practise shots recorded for it
 * A club stores an arbitrary number of PracticeShot Objects
 */
public class Club {

    public static final int RECENT_WINDOW = 10;

    private final ClubType type;
    private final List<PracticeShot> shots;

    /**
     * REQUIRES: type is not a null
     * EFFECTS: Contructs a Club of the given type with no recorded shots
     */
    public Club(ClubType type) {
        this.type = type;
        this.shots = new ArrayList<>();
    }

    /**
     * MODIFIES: this
     * EFFECTS: adds the given shot to club's shot history
     */
    public void addShot(PracticeShot shot) {
        shots.add(shot);
    }

    public List<PracticeShot> getShots() {
        return Collections.unmodifiableList(shots);
    }

    public ClubType getType() {
        return type;
    }

    /**
     * EFFECTS: returns the average yards of the most recent RECENT_WINDOWS shots
     * if fewer shots exist, returns the average of all recorded shots
     * returns 0 if there are no recorded shots
     */
    public int getRecentAverageYards() {
        if (shots.isEmpty()) {
            return 0;
        }

        int count = Math.min(RECENT_WINDOW, shots.size());
        int start = shots.size() - count;

        int sum = 0;
        for (int i = start; i < shots.size(); i++) {
            sum += shots.get(i).getYards();
        }

        return (int) Math.round((double) sum / count);
    }
}
