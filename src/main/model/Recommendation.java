package model;

/**
 * Represents a recommended club choice and swing power for a given target
 * distance.
 */
public class Recommendation {

    private final ClubType clubType;
    private final int powerPercent;

    /**
     * REQUIRES: clubType is not null and powerPercent > 0
     * EFFECTS: constructs a recommendation with the given club type and swing power
     * percentage
     */
    public Recommendation(ClubType clubType, int powerPercent) {
        this.clubType = clubType;
        this.powerPercent = powerPercent;
    }

    public ClubType getClubType() {
        return clubType;
    }

    public int getPowerPercent() {
        return powerPercent;
    }
}