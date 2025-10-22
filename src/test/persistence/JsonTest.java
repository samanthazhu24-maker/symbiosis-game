
// Modeled after the CPSC210 JsonSerializationDemo sample application

package persistence;

import model.Player;
import model.Plant;
import model.Region;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class JsonTest {

    protected void checkPlayer(int nourishment, int sanity, int memory, Player player) {
        assertEquals(nourishment, player.getNourishment());
        assertEquals(sanity, player.getSanity());
        assertEquals(memory, player.getMemoryLevel());
    }

    protected void checkPlant(String species, int nutrition, int sanityDrain, int memoryDrain, Plant p) {
        assertEquals(species, p.getSpecies());
        assertEquals(nutrition, p.getNutrition());
        assertEquals(sanityDrain, p.getSanityDrain());
        assertEquals(memoryDrain, p.getMemoryDrain());
    }

    protected void checkRegion(String name, boolean explored, Region r) {
        assertEquals(name, r.getName());
        assertEquals(explored, r.isExplored());
    }
}

