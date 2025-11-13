package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class JsonObject implements JsonEntity {

    private ArrayList<JsonValue<String, Object>> downstream;

    public static JsonObject newJsonObject() {
        JsonObject jo = new JsonObject();
        jo.downstream = new ArrayList<>();
        return jo;
    }

    public JsonObject addNewField(String key, Object object) {
        downstream.add(new JsonValue<>(key, object));
        return this;
    }

    public JsonValue<String, Object> findKey(String key) {
        for (JsonValue<String, Object> a : downstream) {
            if (a.getKey().equalsIgnoreCase(key))
                return a;
        }
        return null;
    }

}
