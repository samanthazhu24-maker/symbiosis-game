package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class RegionTest {

    private Region testRegion;
    private Plant safePlant;
    private Plant mutantPlant;

    @BeforeEach
    void runBefore() {
        testRegion = new Region("Downtown alley");
        safePlant =  new Plant("Sunflower", "Bright and tasty!", 
            25, 0, 0);
        mutantPlant = new Plant("Mutated Sunflower", "It's warm.",
            20, 20, 20);
    }

    @Test
    void testConstructor() {
        assertEquals("Downtown alley", testRegion.getName());
        assertFalse(testRegion.isExplored());
        assertNotNull(testRegion.getRegionPlants());

        // because hotspot boolean is generated randomly
        assertNotNull(testRegion.isHotSpot());

    }

    @Test
    void testExplored() {
        assertFalse(testRegion.isExplored());
        testRegion.markExplored();
        assertTrue(testRegion.isExplored());
    }

    @Test
    void testRemovePlants() {
        List<Plant> regionPlants = testRegion.getRegionPlants();
        int initSize = regionPlants.size();

        regionPlants.add(safePlant);
        regionPlants.add(mutantPlant);

        assertEquals(initSize + 2, regionPlants.size());
        testRegion.removePlant(safePlant);
        assertEquals(initSize + 1, regionPlants.size());
        assertFalse(regionPlants.contains(safePlant));
        assertTrue(regionPlants.contains(mutantPlant));

        testRegion.removePlant(mutantPlant);
        assertEquals(initSize, regionPlants.size());
        assertFalse(regionPlants.contains(mutantPlant));
    }

}
