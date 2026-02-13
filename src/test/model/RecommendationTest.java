package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class RecommendationTest {

    @Test
    public void testConstructorAndGetters() {
        Recommendation rec = new Recommendation(ClubType.IRON_7, 95);

        assertEquals(ClubType.IRON_7, rec.getClubType());
        assertEquals(95, rec.getPowerPercent());
    }
}