package model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PracticeShotTest {

    @Test
    public void testConstructorAndGetter() {
        PracticeShot shot = new PracticeShot(180);
        assertEquals(180, shot.getYards());
    }
}
