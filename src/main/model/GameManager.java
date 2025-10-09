package model;

import java.util.List;

/*
 * Controls the game and tracks its state
 *
 * Keeps track of the player, all regions in the city, and the current day.
 * Handles actions like scanning/exploring regions
 * Determines if the game has ended
 */

public class GameManager {

    private Player player;
    private List<Region> regions;
    private int daysLeft;

    private int dailyNourishmentLoss = 40; // default value

// EFFECTS: constructs a GameManager with given player, list of regions, and total days
    public GameManager(Player player, List<Region> regions, int daysLeft) {
        this.player = player;
        this.regions = regions;
        this.daysLeft = daysLeft;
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
        if(daysLeft==0 || player.isInsane() || player.isDead()){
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

    // MODIFIES: player
    // EFFECTS: prints out whether region is a hotspot
    public String scanRegion(Region region) {
        return "";// stub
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

    // setters
    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setRegions(List<Region> regions) {
        this.regions = regions;
    }

    public void setDaysLeft(int daysLeft) {
        this.daysLeft = daysLeft;
    }

}
