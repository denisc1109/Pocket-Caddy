package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClubTest {
    private Club club;

    @BeforeEach
    public void runBefore() {
        club = new Club(ClubType.IRON_7);
    }

    @Test
    public void testConstructor() {
        assertEquals(ClubType.IRON_7, club.getType());
        assertEquals(0, club.getShots().size());
    }

    @Test
    public void testAddShot() {
        club.addShot(new PracticeShot(180));
        assertEquals(1, club.getShots().size());
        assertEquals(180, club.getShots().get(0).getYards());
    }

    @Test
    public void testRecentAverageNoShots() {
        assertEquals(0, club.getRecentAverageYards());
    }

    @Test
    public void testRecentAverageFewerThanWindow() {
        club.addShot(new PracticeShot(180));
        club.addShot(new PracticeShot(182));
        club.addShot(new PracticeShot(178));
        assertEquals(180, club.getRecentAverageYards());
    }

    @Test
    public void testRecentAverageMoreThanWindowUsesMostRecent() {
        for (int i = 0; i < 10; i++) {
            club.addShot(new PracticeShot(100));
        }
        club.addShot(new PracticeShot(200));
        club.addShot(new PracticeShot(200));

        // 12 shots added total
        // Most recent 10 shots are 8 x 100 and 2 x 200
        // Average is 120
        assertEquals(120, club.getRecentAverageYards());
    }

    // Tests that getShots() returns an unmodifiable list.
    // ensures callers cannot directly modify shot history
    @Test
    public void testGetShotsUnmodifiable() {
        club.addShot(new PracticeShot(180));
        List<PracticeShot> shots = club.getShots();
        assertThrows(UnsupportedOperationException.class,
                () -> shots.add(new PracticeShot(181)));
    }
}
