package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a golf bag containing the predetermined set of clubs used by
 * program.
 */
public class Bag {

    private final List<Club> clubs;

    /**
     * EFFECTS: constructs a bag containing one Club for each ClubType, with no
     * recorded shots
     */
    public Bag() {
        clubs = new ArrayList<>();
        for (ClubType type : ClubType.values()) {
            clubs.add(new Club(type));
        }
    }

    public List<Club> getClubs() {
        return Collections.unmodifiableList(clubs);
    }

    /**
     * REQUIRES: type is not null
     * EFFECTS: returns the club in this bag with the given type
     */
    public Club getClub(ClubType type) {
        for (Club club : clubs) {
            if (club.getType() == type) {
                return club;
            }
        }
        return null;
    }
}