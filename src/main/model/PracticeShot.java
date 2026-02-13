package model;

// Represents a single recorded practice shot, recording the distance in yards
public class PracticeShot {
    private final int yards;

    /**
     * REQUIRES: yards > 0
     * EFFECTS: constructs a practise shot with the given carry distance in yards
     */
    public PracticeShot(int yards) {
        this.yards = yards;
    }

    /**
     * EFFECTS: returns the carry distance of shot in yards
     */
    public int getYards() {
        return yards;
    }
}