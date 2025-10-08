package model;

import java.util.ArrayList;
import java.util.List;

/*
 * Represents a plant the player can eat
 * 
 * Each plant has a species name, and restores a certain amount of hunger
 * Some plants also reduce player's memory or sanity when eaten
 */

public class Plant {

    private String species;
    private String description;
    private int nutrition;
    private int sanityDrain;
    private int memoryDrain;

    // public static final List<Plant> PLANT_DATABASE = new ArrayList<>();

    // static {
    //     PLANT_DATABASE.add(new Plant("Sunflower", 20, 0, 0, "Bright and edible"));
    //     PLANT_DATABASE.add(new Plant("Mutated Nightshade", 15, 10, 5, "Dangerous mutated plant"));
    // }
    
    // EFFECTS: constructs a Plant object with given species name, description, 
    //  nutrition level, sanityDrain, and memoryDrain
    public Plant(String sp, String descr, int nutri, int sanDrain, int memDrain) {
        this.species = sp;
        this.description = descr;
        this.nutrition = nutri;
        this.sanityDrain = sanDrain;
        this.memoryDrain = memDrain;
    }


    // getters

    public String getSpecies() {
        return species;
    }

    public String getDescription() {
        return description;
    }

    public int getNutrition() {
        return nutrition;
    }

    public int getSanityDrain() {
        return sanityDrain;
    }

    public int getMemoryDrain() {
        return memoryDrain;
    }



}
