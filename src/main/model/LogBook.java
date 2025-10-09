package model;

import java.util.ArrayList;
import java.util.List;

/*
 * Represents the player's logbook of radiation hotspots.
 *
 * Stores the scanned and logged hotspot regions
 * Contains methods to add, remove, and view logged hotspots
 */

public class LogBook {

    private List<Region> loggedRegions;

    // EFFECTS: constructs an empty LogBook object
    public LogBook() {
        this.loggedRegions = new ArrayList<Region>();
    }

    // MODIFIES: this
    // EFFECTS: adds given region to logbook if not already logged
    public void addRegion(Region r) {
        if (!isLogged(r)) {
            loggedRegions.add(r);
        }
       
    }

    // MODIFIES: this
    // EFFECTS: removes given region to logbook, if present
    public void removeRegion(Region r) {
        loggedRegions.remove(r);
    }

    // EFFECTS: returns true if given region is already in logbook
    public boolean isLogged(Region r) {
        return loggedRegions.contains(r);
    }

    // getters

    public List<Region> getLoggedRegions() {
        return loggedRegions;
    }

}
