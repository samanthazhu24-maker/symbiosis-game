package model;

import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

/*
 * Represents a location in the city that the player can explore
 * 
 * Stores a radiation level and plants present in the region
 * Tracks if region has been explored, and if it is a radiation hotspot
 */

public class Region implements Writable {

    private String name;
    private List<Plant> plants;
    private boolean hotSpot;
    private boolean explored;


    // EFFECTS: constructs a Region object with the given name;
    //          randomly generates a list of plants (may be empty);
    //          randomly determines if the region is a radiation hotspot 
    public Region(String name) {
        this.name = name;
        this.explored = false;

        Random rand = new Random();
        this.hotSpot = rand.nextBoolean();

        // generating random plants in region
        this.plants = new ArrayList<Plant>();
        int plantCount = 1 + rand.nextInt(5); // 1 to 6 plants
        List<Plant> allPlants = Plant.PLANT_DATABASE;
        for (int i = 0; i < plantCount; i++) {
            int randomIndex = rand.nextInt(allPlants.size());
            Plant selectedPlant = allPlants.get(randomIndex);
            plants.add(selectedPlant);
        }


    }

        // Static region database
    public static final List<Region> REGION_DATABASE = new ArrayList<>();

    static {
        REGION_DATABASE.add(new Region("Downtown Alley"));
        REGION_DATABASE.add(new Region("City Center"));
        REGION_DATABASE.add(new Region("Graveyard"));
        REGION_DATABASE.add(new Region("Burned Square"));
        REGION_DATABASE.add(new Region("Public Library"));
        REGION_DATABASE.add(new Region("Homeless Shelter"));
        REGION_DATABASE.add(new Region("Sketchy Mall"));
        REGION_DATABASE.add(new Region("City Hospital"));
        REGION_DATABASE.add(new Region("Overcooked Lake"));
        REGION_DATABASE.add(new Region("Peace Memorial Museam"));
        REGION_DATABASE.add(new Region("Chinatown"));
        REGION_DATABASE.add(new Region("Charred Café street"));
    }


    // MODIFIES: this
    // EFFECTS: marks this region as explored
    public void markExplored() {
        this.explored = true;
    }

    // REQUIRES: p exists in region's plants
    // MODIFIES: this
    // EFFECTS: removes given plant from region's list of plants
    public void removePlant(Plant p) {
        plants.remove(p);
    }

    // getters

    public String getName() {
        return name;
    }

    public List<Plant> getRegionPlants() {
        return plants;
    }

    public boolean isHotSpot() {
        return hotSpot;
    }

    public void setHotSpot(boolean hotSpot) {
        this.hotSpot = hotSpot;
    }

    public boolean isExplored() {
        return explored;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("hotSpot", hotSpot);
        json.put("explored", explored); 
        json.put("plants", plantsToJson());
        return json;
    }


    // EFFECTS: returns backpack contents as JSON array
    private JSONArray plantsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Plant p : plants) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }

    

}


