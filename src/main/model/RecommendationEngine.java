package model;

/**
 * Computes club and swing power recommendations based on bag data.
 * ONLY DISTANCE FOR PHASE 1
 */

public class RecommendationEngine {

    /**
     * REQUIRES: bag is not null and targetDistance > 0
     * EFFECTS: returns a Recommendation containing the club whose recent
     * average is closest to targetDistance and the suggested swing power percent
     */
    public Recommendation recommend(Bag bag, int targetDistance) {
        Club bestClub = null;
        int bestDiff = Integer.MAX_VALUE;

        for (Club club : bag.getClubs()) {
            int avg = club.getRecentAverageYards();
            if (avg == 0) {
                continue;
            }

            int diff = Math.abs(targetDistance - avg);
            if (diff < bestDiff) {
                bestDiff = diff;
                bestClub = club;
            }
        }

        if (bestClub == null) {
            return null;
        }

        int avg = bestClub.getRecentAverageYards();
        int power = (int) Math.round((double) targetDistance / avg * 100);

        EventLog.getInstance().logEvent(
                new Event("Generated recommendation: " + bestClub.getType()
                        + " at " + power + "% power for " + targetDistance + " yards"));

        return new Recommendation(bestClub.getType(), power);
    }
}