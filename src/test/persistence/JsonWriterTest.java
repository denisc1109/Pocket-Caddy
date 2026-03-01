package persistence;

import model.Bag;
import model.ClubType;
import model.PracticeShot;

import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        JsonWriter writer = new JsonWriter("./data/\0illegal.json");
        assertThrows(FileNotFoundException.class, writer::open);
    }

    @Test
    void testWriterGeneralBag() throws IOException {
        Bag bag = new Bag();
        bag.getClub(ClubType.IRON_7).addShot(new PracticeShot(180));
        bag.getClub(ClubType.IRON_7).addShot(new PracticeShot(182));
        bag.getClub(ClubType.DRIVER).addShot(new PracticeShot(250));

        JsonWriter writer = new JsonWriter("./data/testWriterBag.json");
        writer.open();
        writer.write(bag);
        writer.close();

        JsonReader reader = new JsonReader("./data/testWriterBag.json");
        Bag loaded = reader.read();

        assertEquals(2, loaded.getClub(ClubType.IRON_7).getShots().size());
        assertEquals(1, loaded.getClub(ClubType.DRIVER).getShots().size());
    }
}