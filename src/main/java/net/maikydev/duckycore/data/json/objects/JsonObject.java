package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;
import lombok.Setter;
import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.JsonStringification;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
@Setter
public class JsonObject implements JsonEntity {

    private ArrayList<JsonValue> downstream;

    @Deprecated
    public static JsonObject newJsonObject() {
        JsonObject jo = new JsonObject();
        jo.downstream = new ArrayList<>();
        return jo;
    }

    private JsonObject () {}

    public static JsonObject build() {
        JsonObject jo = new JsonObject();
        jo.downstream = new ArrayList<>();
        return jo;
    }

    @Deprecated
    public JsonObject addNewField(String key, Object object) {
        downstream.add(new JsonValue(key, object));
        return this;
    }

    public JsonObject add(String key, Object object) {
        if (downstream == null) downstream = new ArrayList<>();
        downstream.add(new JsonValue(key, object));
        return this;
    }

    public JsonArray addArray(String key) {
        JsonArray array = JsonArray.build();
        downstream.add(new JsonValue(key, array));
        return array;
    }

    public JsonObject addObject(String key) {
        downstream.add(new JsonValue(key, JsonObject.build()));
        return this;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return ! You must check the JsonValue manually! Use find[Type] methods.
     */
    public JsonValue findKey(String key) {
        if (downstream == null) return null;
        if (key == null) return downstream.stream().findFirst().get();
        int delim = key.indexOf('.');

        String first = delim == -1 ? key : key.substring(0, delim);
        String rest = delim == -1 ? null : key.substring(delim + 1);

        for (JsonValue a : downstream) {
            if (a.getKey().equalsIgnoreCase(first)) {
                if (rest == null) return a;
                if (a.isObject()) return a.getObject().findKey(rest);
            }
        }
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public String findString(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getString();
        return null;
    }

    public Boolean findBoolean(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getBoolean();
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public Integer findInteger(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getInteger();
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public Double findDouble(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getDouble();
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public Long findLong(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getLong();
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public JsonObject findObject(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getObject();
        return null;
    }

    /**
     * It will search for a key inside the object and recursively go downstream
     * @param key You can use key.key.key ... to go recursive indide the JSON.
     * @return Ths value if found or null.
     */
    public JsonArray findArray(String key) {
        JsonValue search = findKey(key);
        if (search != null) return search.getArray();
        return null;
    }

    public Map<String, JsonObject> objectList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getObject
        ));
    }

    public Map<String, JsonArray> arrayList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getArray
        ));
    }

    public Map<String, Integer> integerList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getInteger
        ));
    }

    public Map<String, Boolean> booleanList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getBoolean
        ));
    }

    public Map<String, Double> doubleList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getDouble
        ));
    }

    public Map<String, String> stringList() {
        return downstream.stream().collect(Collectors.toMap(
                JsonValue::getKey, JsonValue::getString
        ));
    }


    public String stringify() {
        return DuckyJson.asString(this);
    }

    @Override
    public String toString() {
        if (downstream == null) return null;
        return DuckyJson.asString(this);
    }

}
