package model;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import persistence.Writable;

/*
 * Represents a plant the player can eat
 * 
 * Each plant has a species name, and restores a certain amount of hunger
 * Some plants also reduce player's memory or sanity when eaten
 */

public class Plant implements Writable {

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

    // Static plant database
    public static final List<Plant> PLANT_DATABASE = new ArrayList<>();

    static {
        PLANT_DATABASE.add(new Plant("Sunflower", "Bright and edible!", 15, 
                0, 0));
        PLANT_DATABASE.add(new Plant("Potato Plant", "Delicious and Hearty.", 30, 
                0, 0));        
        PLANT_DATABASE.add(new Plant("Wakeflower", "It's warm.", 15, 
                10, 5));
        PLANT_DATABASE.add(new Plant("Fasciated Daisy", 
                "Looking at it makes your intestines hurt, but at least it smells fine.", 
                10, 
                5, 5));       
        PLANT_DATABASE.add(new Plant("Veined Tomato", 
                "Its stalks pulsate with a strange red liquid. Smells like pennies.", 
                20, 15, 20));
        PLANT_DATABASE.add(new Plant("Dermafruit", "Berries with tiny, wriggling pores.", 
                10, 10, 10));
        // add more plants as needed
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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("species", species);
        json.put("description", description);
        json.put("nutrition", nutrition);
        json.put("sanityDrain", sanityDrain);
        json.put("memoryDrain", memoryDrain);
        return json;
    }


}
