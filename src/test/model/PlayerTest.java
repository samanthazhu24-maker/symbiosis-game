package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    private Player testPlayer;
    private Plant safePlant;
    private Plant mutantPlant;
    
    @BeforeEach
    void runBefore() {

        testPlayer = new Player();
        safePlant =  new Plant("Sunflower", "Bright and tasty!", 
                25, 0, 0);
        mutantPlant = new Plant("Wakeflower", "It's warm.",
                20, 20, 20);

    }

    @Test
    void testConstructor() {
        assertEquals(100, testPlayer.getNourishment());
        assertEquals(100, testPlayer.getSanity());
        assertEquals(100, testPlayer.getMemoryLevel());
        assertNotNull(testPlayer.getBackpackContents());
        assertEquals(0, testPlayer.getBackpackContents().size());    

    }

    @Test
    void testAddPlant() {
        testPlayer.addPlant(safePlant);
        List<Plant> contents = testPlayer.getBackpackContents();
        assertTrue(contents.contains(safePlant)); 
        assertFalse(contents.isEmpty());

    }

    @Test
    void testAddMultiplePlants() {
        testPlayer.addPlant(safePlant);
        testPlayer.addPlant(mutantPlant);
        List<Plant> contents = testPlayer.getBackpackContents(); 
        assertEquals(2, contents.size());
        assertTrue(contents.contains(safePlant)); 
        assertTrue(contents.contains(mutantPlant)); 

    }


    @Test
    void testEatSafePlant() {
        testPlayer.setNourishment(10);
        testPlayer.addPlant(safePlant);
        testPlayer.eatPlant(safePlant);
        assertEquals(0,testPlayer.getBackpackContents().size());
        assertEquals(35, testPlayer.getNourishment());
        assertEquals(100, testPlayer.getSanity());
        assertEquals(100, testPlayer.getMemoryLevel());
    }

    @Test
    void testEatSafeAndMutantPlant() {
        testPlayer.setNourishment(10);
        testPlayer.addPlant(safePlant);
        testPlayer.addPlant(mutantPlant);

        testPlayer.eatPlant(safePlant);
        assertEquals(1,testPlayer.getBackpackContents().size());
        assertFalse(testPlayer.getBackpackContents().contains(safePlant));
        assertEquals(35, testPlayer.getNourishment());

        testPlayer.eatPlant(mutantPlant);
        assertEquals(0,testPlayer.getBackpackContents().size());
        assertFalse(testPlayer.getBackpackContents().contains(mutantPlant));
        assertEquals(55, testPlayer.getNourishment());
        assertEquals(80, testPlayer.getSanity());
        assertEquals(80, testPlayer.getMemoryLevel());

    }

    @Test
    void testStatsWithinBoundaries() {
        testPlayer.setNourishment(81);
        testPlayer.setSanity(19);
        testPlayer.setMemoryLevel(19);
        testPlayer.addPlant(mutantPlant);
        testPlayer.eatPlant(mutantPlant);

        assertEquals(100, testPlayer.getNourishment());
        assertEquals(0, testPlayer.getSanity());
        assertEquals(0, testPlayer.getMemoryLevel());
    }

    @Test
    void testIsNOtDeadOrInsane() {
        assertFalse(testPlayer.isDead());
        assertFalse(testPlayer.isInsane());

    }

    @Test
    public void testIsDead() {
        Plant badPlant = new Plant("Rotten", "Bad", -120, 0, 0);
        testPlayer.addPlant(badPlant);
        testPlayer.eatPlant(badPlant);

        assertTrue(testPlayer.isDead());
    }

    @Test
    public void testIsInsane() {
        Plant badPlant = new Plant("Mutant", "Insanity", 0, 200, 0);
        testPlayer.addPlant(badPlant);
        testPlayer.eatPlant(badPlant);

        assertTrue(testPlayer.isInsane());
    }


}

