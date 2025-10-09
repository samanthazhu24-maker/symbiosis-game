package model;

import java.util.*;

/*
 * Represents a location in the city that the player can explore
 * 
 * Stores a radiation level and plants present in the region
 * Tracks if region has been explored, and if it is a radiation hotspot
 */

public class Region {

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

        this.plants = new ArrayList<Plant>();
    }

    // MODIFIES: this
    // EFFECTS: marks this region as explored
    public void markExplored() {
       this.explored = true;
    }

    // REQUIRES: p exists in region's plants
    // MODIFIES: this
    // EFFECTS: removes given plant from region's list of plants
    public void removePlant(Plant p){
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

    public boolean isExplored() {
        return explored;
    }



}


