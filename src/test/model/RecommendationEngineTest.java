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
        Recommendation rec = engine.recommend(bag, 185);

        // 185 is between 180 and 200
        // But IRON_7 is closer
        assertEquals(ClubType.IRON_7, rec.getClubType());
    }

    @Test
    public void testRecommendPowerPercentCalculation() {
        Recommendation rec = engine.recommend(bag, 180);

        // If average is 180, power should be 100%
        assertEquals(100, rec.getPowerPercent());
    }

    @Test
    public void testRecommendNoDataReturnsNull() {
        Bag emptyBag = new Bag();
        RecommendationEngine e = new RecommendationEngine();
        assertEquals(null, e.recommend(emptyBag, 150));
    }

    @Test
    public void testRecommendUpdatesBestClubWhenCloserFoundLater() {
        Bag b = new Bag();
        RecommendationEngine e = new RecommendationEngine();

        // First candidate (diff 50)
        b.getClub(ClubType.IRON_7).addShot(new PracticeShot(150));

        // Later candidate is closer (diff 10)
        b.getClub(ClubType.IRON_6).addShot(new PracticeShot(190));

        Recommendation rec = e.recommend(b, 200);
        assertEquals(ClubType.IRON_6, rec.getClubType());
    }
}