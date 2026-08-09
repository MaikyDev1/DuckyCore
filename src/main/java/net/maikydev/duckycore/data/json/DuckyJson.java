package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonEntity;
import net.maikydev.duckycore.data.json.objects.JsonObject;

public class DuckyJson {

    @Deprecated
    public static String deserialization(JsonEntity json) {
        if (json instanceof JsonArray)
            return JsonStringification.toString((JsonArray) json);
        return JsonStringification.toString((JsonObject) json);
    }
    @Deprecated
    public static JsonEntity serialization(String json) {
        return JsonParser.parse(json);
    }

    /**
     * This is the operation to turn a String or an Object into a JsonObject
     * @param object
     * @return
     */
    public static JsonObject toJsonObject(Object object) {
        if (object instanceof String) {
            JsonEntity entity = JsonParser.parse((String) object);
            if (entity instanceof JsonObject) return (JsonObject) entity;
            return null;
        }
        return null;
    }

    /**
     * This is the operation to turn a String or an Object into a JsonObject
     * @param object
     * @return
     */
    public static JsonObject toJsonArray(Object object) {
        return null;
    }

    public static String asString(JsonEntity json) {
        if (json instanceof JsonObject) {
            return JsonStringification.toString((JsonObject) json);
        }
        return JsonStringification.toString((JsonArray) json);
    }

}
