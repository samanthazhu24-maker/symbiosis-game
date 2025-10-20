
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
        return null;
    }

    // MODIFIES: gm
    // EFFECTS: parses Player from JSON object and adds them to GameManager
    private void addPlayer(GameManager gm, JSONObject jsonObject) {

    }

    // MODIFIES: gm
    // EFFECTS: parses LogBook from JSON object and adds them to GameManager
    private void addLogBook(GameManager gm, JSONObject jsonObject) {

    }

    // MODIFIES: gm
    // EFFECTS: parses Regions from JSON array and adds them to GameManager
    private void addRegions(GameManager gm, JSONArray jsonArray) {

    }

}
