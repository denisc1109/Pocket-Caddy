package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BagTest {

    private Bag bag;

    @BeforeEach
    public void runBefore() {
        bag = new Bag();
    }

    @Test
    public void testConstructorInitializesAllClubs() {
        List<Club> clubs = bag.getClubs();
        assertEquals(ClubType.values().length, clubs.size());
    }

    @Test
    public void testGetClubReturnsCorrectClub() {
        assertEquals(ClubType.IRON_7,
                bag.getClub(ClubType.IRON_7).getType());
    }

    @Test
    public void testGetClubNotFound() {
        // null test?
        assertNull(bag.getClub(null));
    }
}