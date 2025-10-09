package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class PlantTest {

    private Plant testPlant;

    @BeforeEach
    void runBefore() {
        testPlant = new Plant("Veined Tomato", 
        "Its stalks pulsate with a dark red liquid. Smells like pennies.", 
        30, 30, 30);
    }

    @Test
    void testConstructor() {
        assertEquals("Veined Tomato", testPlant.getSpecies());
        assertEquals("Its stalks pulsate with a dark red liquid. Smells like pennies.", 
                testPlant.getDescription());
        assertEquals(30, testPlant.getNutrition());
        assertEquals(30, testPlant.getSanityDrain());
        assertEquals(30, testPlant.getMemoryDrain());

    }

}
