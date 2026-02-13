package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecommendationEngineTest {

    private Bag bag;
    private RecommendationEngine engine;

    @BeforeEach
    public void runBefore() {
        bag = new Bag();
        engine = new RecommendationEngine();

        // Set up averages
        bag.getClub(ClubType.IRON_7).addShot(new PracticeShot(180));
        bag.getClub(ClubType.IRON_6).addShot(new PracticeShot(200));
    }

    @Test
    public void testRecommendChoosesClosestClub() {
        Recommendation rec = engine.recommend(bag, 190);

        // 190 is equally 10 away from 180 and 200
        // But IRON_7 will be found first based on the enum order
        assertEquals(ClubType.IRON_7, rec.getClubType());
    }

    @Test
    public void testRecommendPowerPercentCalculation() {
        Recommendation rec = engine.recommend(bag, 180);

        // If average is 180, power should be 100%
        assertEquals(100, rec.getPowerPercent());
    }
}