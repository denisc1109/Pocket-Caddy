package persistence;

import model.Bag;
import model.ClubType;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        assertThrows(IOException.class, reader::read);
    }

    @Test
    void testReaderEmptyBag() throws IOException {
        JsonReader reader = new JsonReader("./data/emptyBag.json");
        Bag bag = reader.read();

        assertEquals(0, bag.getClub(ClubType.IRON_7).getShots().size());
        assertEquals(0, bag.getClub(ClubType.DRIVER).getShots().size());
    }

    @Test
    void testReaderGeneralBag() throws IOException {
        JsonReader reader = new JsonReader("./data/testBag.json");
        Bag bag = reader.read();

        assertEquals(2, bag.getClub(ClubType.IRON_7).getShots().size());
        assertEquals(1, bag.getClub(ClubType.DRIVER).getShots().size());
    }
}