package persistence;

import model.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }


    @Test
    void testWriterEmptyGameManager() {
        try {
            Player player = new Player();
            GameManager gm = new GameManager(player, new ArrayList<>(), 10);

            JsonWriter writer = new JsonWriter("./data/testWriterEmptyGameManager.json");
            writer.open();
            writer.write(gm);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyGameManager.json");
            GameManager loadedGm = reader.read();

            assertEquals(100, loadedGm.getPlayer().getNourishment());
            assertEquals(100, loadedGm.getPlayer().getSanity());
            assertEquals(100, loadedGm.getPlayer().getMemoryLevel());

            assertEquals(0, loadedGm.getRegions().size());
            assertEquals(0, loadedGm.getLogbook().getLoggedRegions().size());
            assertEquals(10, loadedGm.getDaysLeft());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralGameManager() {
        try {
            Player player = new Player();
            player.setNourishment(80);
            player.setSanity(90);
            player.setMemoryLevel(95);

            List<Region> regions = new ArrayList<>();
            Region r1 =  Region.REGION_DATABASE.get(0);
            r1.markExplored();
            regions.add(r1);

            GameManager gm = new GameManager(player, regions, 5);
            gm.getPlayer().addPlant(new Plant("Aloe Vera", "Medicinal", 10, 0, 0));
            gm.getLogbook().addRegion(r1);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralGameManager.json");
            writer.open();
            writer.write(gm);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralGameManager.json");
            GameManager loadedGm = reader.read();

            assertEquals(80, loadedGm.getPlayer().getNourishment());
            assertEquals(90, loadedGm.getPlayer().getSanity());
            assertEquals(95, loadedGm.getPlayer().getMemoryLevel());

            assertEquals(1, loadedGm.getRegions().size());
            assertEquals(1, loadedGm.getPlayer().getBackpackContents().size());
            assertEquals("Aloe Vera", loadedGm.getPlayer().getBackpackContents().get(0).getSpecies());
            assertEquals(1, loadedGm.getLogbook().getLoggedRegions().size());
            assertEquals("Downtown Alley", loadedGm.getLogbook().getLoggedRegions().get(0).getName());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
