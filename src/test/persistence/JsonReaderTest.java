// Modeled after the CPSC210 JsonSerializationDemo sample application

package persistence;

import model.*;
import java.io.File;
import org.junit.jupiter.api.Test;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            GameManager gm = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyGameManager() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyGameManager.json");
        try {
            GameManager gm = reader.read();

            // Check player starts with full stats
            checkPlayer(100, 100, 100, gm.getPlayer());

            // Check regions and logbook are empty
            assertEquals(0, gm.getRegions().size());
            assertEquals(0, gm.getLogbook().getLoggedRegions().size());

            // Check default days left
            assertEquals(10, gm.getDaysLeft()); // or whatever your default is
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderProgressedGameManager() {
        JsonReader reader = new JsonReader("./data/testReaderProgressedGameManager.json");
        try {
            GameManager gm = reader.read();

            // Check player stats restored
            checkPlayer(80, 90, 95, gm.getPlayer()); // use expected values from JSON

            // Check regions exist
            List<Region> regions = gm.getRegions();
            assertEquals(5, regions.size()); // number of regions in JSON

            // // Check at least one region is explored
            // boolean anyExplored = regions.stream().anyMatch(Region::isExplored);
            // assertTrue(anyExplored);

            // Check player's backpack has items
            assertTrue(gm.getPlayer().getBackpackContents().size() > 0);

            // Check logbook has logged regions
            assertTrue(gm.getLogbook().getLoggedRegions().size() > 0);

            // verify that plants removed from regions match backpack items
            for (Region r : gm.getRegions()) {
                for (Plant p : r.getRegionPlants()) {
                    assertFalse(gm.getPlayer().getBackpackContents().contains(p));
                }
            }

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}