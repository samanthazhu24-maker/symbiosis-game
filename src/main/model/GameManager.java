package model;

import java.util.List;
import persistence.Writable;
import org.json.JSONArray;
import org.json.JSONObject;


/*
 * Controls the game and tracks its state
 *
 * Keeps track of the player, all regions in the city, and the current day.
 * Handles actions like scanning/exploring regions
 * Determines if the game has ended
 */

public class GameManager implements Writable {

    private Player player;
    private List<Region> regions;
    private LogBook logbook;
    private int daysLeft;

    private int dailyNourishmentLoss = 40; // default value

// EFFECTS: constructs a GameManager with given player, list of regions, and total days
    public GameManager(Player player, List<Region> regions, int daysLeft) {
        this.player = player;
        this.regions = regions;
        this.daysLeft = daysLeft;
        this.logbook = new LogBook();
    }

    // stub methods

    // MODIFIES: this
    // EFFECTS: decreases day count by 1
    public void nextDay() {
        daysLeft = Math.max(daysLeft - 1, 0); // prevents negative days
        // decrease nourishment daily
        int newNourishment = player.getNourishment() - dailyNourishmentLoss; 
        player.setNourishment(Math.max(newNourishment, 0)); // don't go below 0
    }

    // EFFECTS: returns true if no days remain, player has died, or player has gone insane
    public boolean isGameOver() {
        if (daysLeft == 0 || player.isInsane() || player.isDead()) {
            return true;
        }
        return false;
    }

    // MODIFIES: this, region
    // EFFECTS: marks the given region as explored, and
    //          returns a list of plants in the region
    public List<Plant> exploreRegion(Region region) {
        region.markExplored();
        return region.getRegionPlants();
    }

    // getters and setters
    public Player getPlayer() {
        return player;
    }

    public List<Region> getRegions() {
        return regions;
    }

    public int getDaysLeft() {
        return daysLeft;
    }

    public LogBook getLogbook() {
        return logbook;
    }

    public void setDaysLeft(int daysLeft) {
        this.daysLeft = daysLeft;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("daysLeft", daysLeft);
        json.put("player", player.toJson());
        json.put("logbook", logbook.toJson());
        json.put("regions", regionsToJson());
        return json;
    }

    // EFFECTS: returns the regions in this game manager as a JSON array
    private JSONArray regionsToJson() {
        JSONArray jsonArray = new JSONArray();
        
        for (Region r : regions) {
            jsonArray.put(r.toJson());
        }
        return jsonArray;
    }

}
