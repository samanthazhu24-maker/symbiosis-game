package model;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class GameManagerTest {

    private GameManager testGameManager;
    private Player testPlayer;
    private List<Region> regions;
    private Plant testPlant1;
    private Plant testPlant2;
    private Region safeRegion;
    private Region hotSpotRegion;

    @BeforeEach
    void runBefore() {
        testPlayer = new Player();
        safeRegion = new Region("Downtown Alley");
        hotSpotRegion = new Region("Burned Square");
        regions = new ArrayList<>();
        regions.add(safeRegion);
        regions.add(hotSpotRegion);

        testPlant1 =  new Plant("Sunflower", "Bright and tasty!", 
            25, 0, 0);
        testPlant2 = new Plant("Wakeflower", "It's warm.",
            20, 20, 20);
        hotSpotRegion.getRegionPlants().add(testPlant1);
        hotSpotRegion.getRegionPlants().add(testPlant2);
        testGameManager = new GameManager(testPlayer, regions, 10);
    }

    @Test
    void testConstructor() {
        assertEquals(testPlayer, testGameManager.getPlayer());
        assertEquals(10, testGameManager.getDaysLeft());
        assertEquals(regions, testGameManager.getRegions());
        assertNotNull(testGameManager.getLogbook());
    }

    @Test 
    void testNextDay() {
        testGameManager.nextDay();
        assertEquals(9, testGameManager.getDaysLeft());
        assertEquals(60, testGameManager.getPlayer().getNourishment());
        testGameManager.nextDay();
        assertEquals(8, testGameManager.getDaysLeft());
        assertEquals(20, testGameManager.getPlayer().getNourishment());
        
        
        testGameManager.setDaysLeft(1);
        //boundary
        testGameManager.nextDay();
        assertEquals(0, testGameManager.getDaysLeft());
        //doesn't become negative
        testGameManager.nextDay();
        assertEquals(0, testGameManager.getDaysLeft());

    }

    @Test 
    void testIsGameOver() {
        testGameManager.setDaysLeft(0);
        assertTrue(testGameManager.isGameOver());

        testGameManager.setDaysLeft(5);
        testPlayer.setNourishment(0);
        assertTrue(testGameManager.isGameOver());

        testPlayer.setNourishment(50);
        testPlayer.setSanity(0);
        assertTrue(testGameManager.isGameOver());
        testPlayer.setSanity(10);
        assertFalse(testGameManager.isGameOver());
    }

    @Test
    void testExploreRegion() {

        int initSize = hotSpotRegion.getRegionPlants().size();

        List<Plant> returnedPlants = testGameManager.exploreRegion(hotSpotRegion);

        assertTrue(hotSpotRegion.isExplored());

        assertTrue(returnedPlants.contains(testPlant1));
        assertTrue(returnedPlants.contains(testPlant2));

        // region’s plant list is untouched for now
        assertEquals(initSize, hotSpotRegion.getRegionPlants().size());

        
    }


    

}
