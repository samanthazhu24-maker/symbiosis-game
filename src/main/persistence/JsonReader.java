
// Modeled after the CPSC210 JsonSerializationDemo sample application

package persistence;

import model.GameManager;
import model.Player;
import model.LogBook;
import model.Plant;
import model.Region;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads GameManager from file and returns it;
    // throws IOException if an error occurs reading data from file
    public GameManager read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGameManager(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses GameManager from JSON object and returns it
    private GameManager parseGameManager(JSONObject jsonObject) {
        int daysLeft = jsonObject.getInt("daysLeft");
        Player player = new Player(); // or use parsePlayer()
        List<Region> regions = new ArrayList<>();

        GameManager gm = new GameManager(player, regions, daysLeft);

        addPlayer(gm, jsonObject.getJSONObject("player"));
        addRegions(gm, jsonObject.getJSONArray("regions"));
        addLogBook(gm, jsonObject.getJSONObject("logbook")); // optional
        return gm; 
    }

    // // MODIFIES: gm
    // // EFFECTS: parses Player from JSON object and adds them to GameManager
    // private void addPlayer(GameManager gm, JSONObject jsonObject) {
    //     Player player = gm.getPlayer();
    //     player.setNourishment(jsonObject.getInt("nourishment"));
    //     player.setSanity(jsonObject.getInt("sanity"));
    //     player.setMemoryLevel(jsonObject.getInt("memory"));

    //     JSONArray backpackArray = jsonObject.getJSONArray("backpack");
    //     for (Object obj : backpackArray) {
    //         JSONObject plantJson = (JSONObject) obj;
    //         String species = plantJson.getString("species");
    //         String description = plantJson.getString("description");
    //         int nutrition = plantJson.getInt("nutrition");
    //         int sanityDrain = plantJson.getInt("sanityDrain");
    //         int memoryDrain = plantJson.getInt("memoryDrain");
    //         Plant p = new Plant(species, description, nutrition, sanityDrain, memoryDrain);
    //         player.addPlant(p);
    //     }
    // }

    // MODIFIES: gm
    // EFFECTS: parses Player from JSON object and adds them to GameManager
    private void addPlayer(GameManager gm, JSONObject jsonObject) {
        Player player = gm.getPlayer();
        player.setNourishment(jsonObject.getInt("nourishment"));
        player.setSanity(jsonObject.getInt("sanity"));
        player.setMemoryLevel(jsonObject.getInt("memory"));

        JSONArray backpackArray = jsonObject.getJSONArray("backpack");
        for (int i = 0; i < backpackArray.length(); i++) {
            JSONObject plantJson = backpackArray.getJSONObject(i);
            Plant p = new Plant(
                    plantJson.getString("species"),
                    plantJson.getString("description"),
                    plantJson.getInt("nutrition"),
                    plantJson.getInt("sanityDrain"),
                    plantJson.getInt("memoryDrain")
            );
            player.addPlant(p);
        }
    }


    // MODIFIES: gm
    // EFFECTS: parses LogBook from JSON object and adds them to GameManager
    private void addLogBook(GameManager gm, JSONObject jsonObject) {
        LogBook logBook = gm.getLogbook();
        JSONArray array = jsonObject.getJSONArray("loggedRegions");
        for (Object obj : array) {
            String regionName = (String) obj;

            for (Region r : Region.REGION_DATABASE) {
                if (r.getName().equals(regionName)) {
                    logBook.addRegion(r);
                    break;
                }
            }
        }
    }


    // MODIFIES: gm
    // EFFECTS: parses Regions from JSON array and adds them to GameManager
    private void addRegions(GameManager gm, JSONArray jsonArray) {

        for (Object obj : jsonArray) {
            JSONObject jsonRegion = (JSONObject) obj;
            String name = jsonRegion.getString("name");

            Region region = new Region(name); // just create new, ignore database
            region.setHotSpot(jsonRegion.getBoolean("hotSpot"));

            // add plants directly from JSON
            JSONArray plantsArray = jsonRegion.getJSONArray("plants");

            // for (Object plantObj : plantsArray) {
            //     JSONObject plantJson = (JSONObject) plantObj;
            //     String species = plantJson.getString("species");
            //     Plant p = new Plant(species, "", 0, 0, 0); // minimal Plant object
            //     region.getRegionPlants().add(p);
            // } !!! DELETE LATER

            for (Object plantObj : plantsArray) {
                JSONObject plantJson = (JSONObject) plantObj;
                String species = plantJson.getString("species");
                String description = plantJson.getString("description");
                int nutrition = plantJson.getInt("nutrition");
                int sanityDrain = plantJson.getInt("sanityDrain");
                int memoryDrain = plantJson.getInt("memoryDrain");

                Plant p = new Plant(species, description, nutrition, sanityDrain, memoryDrain);
                region.getRegionPlants().add(p);
            }


            gm.getRegions().add(region);
        }
    }

}
