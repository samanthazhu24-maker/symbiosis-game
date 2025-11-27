package model;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

/*
 * Represents the player exploring a post-apocalyptic city
 * 
 *  - Tracks vitals: satiation, sanity, and memory levels
 *  - Maintains a collection of plants in a backpack 
 *  - Player can eat plants, explore regions, and log entries 
 *      inside a log book
 */

public class Player implements Writable {

    private List<Plant> backpack;
    // vitals all range from 0-100
    private int nourishment; 
    private int sanity;
    private int memory;
    
    // EFFECTS: constructs a Player object with full(100) sanity, 
    //  nourishment, memory, and an empty backpack 
    public Player() {
        this.nourishment = 100;
        this.memory = 100;
        this.sanity = 100;
        this.backpack = new ArrayList<Plant>();
    }

    // REQUIRES: backpack contains p
    // MODIFIES: this
    // EFFECTS: nourishment, sanity, and memory levels are updated 
    //  according to the plant's nutrition, sanityDrain, and MemoryDrain levels.
    //  Plant object eaten is also removed from backpack
    public void eatPlant(Plant p) {

        nourishment += p.getNutrition();
        sanity -= p.getSanityDrain();
        memory -= p.getMemoryDrain();

        // clamp values
        nourishment = Math.max(0, Math.min(100, nourishment));
        sanity = Math.max(0, Math.min(100, sanity));
        memory = Math.max(0, Math.min(100, memory));

        backpack.remove(p);    
        EventLog.getInstance().logEvent(new Event("Ate plant: " + p.getSpecies()));   
    }

    // MODIFIES: this
    // EFFECTS: adds the plant p to backpack
    public void addPlant(Plant p) {
        backpack.add(p);
        EventLog.getInstance().logEvent(new Event("Collected plant: " + p.getSpecies()));
    }

    // EFFECTS: returns if player has died of starvation
    // (nourishment <= 0)
    public boolean isDead() {
        return nourishment <= 0;
    }

    // EFFECTS: returns if player has gone insane 
    // (sanity <= 0)
    public boolean isInsane() {
        return sanity <= 0;
    }

    // getters and setters

    public int getNourishment() {
        return nourishment;
    }

    public int getSanity() {
        return sanity;
    }

    public int getMemoryLevel() {
        return memory;
    }

    public List<Plant> getBackpackContents() {
        return backpack;
    }

    public void setNourishment(int n) {
        this.nourishment = n;
    }

    public void setSanity(int s) {
        this.sanity = s;
    }

    public void setMemoryLevel(int m) {
        this.memory = m;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("nourishment", nourishment);
        json.put("sanity", sanity);
        json.put("memory", memory); 
        json.put("backpack", backpackToJson());
        return json;
    }


    // EFFECTS: returns backpack contents as JSON array
    private JSONArray backpackToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Plant p : backpack) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }


}
