
// Modeled after the CPSC210 JsonSerializationDemo sample application

package persistence;

import org.json.JSONObject;

public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
