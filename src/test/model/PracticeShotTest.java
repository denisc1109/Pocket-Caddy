package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PracticeShotTest {

    @Test
    public void testConstructorAndGetter() {
        PracticeShot shot = new PracticeShot(180);
        assertEquals(180, shot.getYards());
    }
}
