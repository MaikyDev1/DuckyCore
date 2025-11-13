package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import net.maikydev.duckycore.data.json.objects.JsonValue;

public class JsonDeserialization {

    /**
     * This function will return a String, a valid JSON object.
     * It will recursive go down in from the root.
     * @param root Any JSON Object.
     * @return valid JSON string
     */
    protected static String deserialize(JsonObject root) {
        if (root.getDownstream().isEmpty()) return "{}";
        StringBuilder json = new StringBuilder();
        json.append("{");
        for (JsonValue<String, Object> subJson : root.getDownstream()) {
            if (subJson.isArray()) {
                json.append("\"").append(subJson.getKey()).append("\":")
                        .append(deserialize(subJson.getArray()))
                        .append(",");
                continue;
            }
            if (subJson.isObject()) {
                json.append("\"").append(subJson.getKey()).append("\":")
                        .append(deserialize(subJson.getObject()))
                        .append(",");
                continue;
            }
            json.append("\"").append(subJson.getKey()).append("\":")
                    .append(subJson.getJsonString())
                    .append(",");
        }
        json.deleteCharAt(json.length() - 1);
        json.append("}");
        return json.toString();
    }

    /**
     * This will create a JSON Array, similar to deserialize(JsonObject)
     * It will recursive go down in from the root.
     * @param root Any JSON Array.
     * @return valid JSON string
     */
    protected static String deserialize(JsonArray root) {
        if (root.getObjects().isEmpty()) return "[]";
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (JsonObject jo : root.getObjects()) {
            for (JsonValue<String, Object> jv : jo.getDownstream()) {
                if (jv.isObject()) {
                    json.append(deserialize(jv.getObject())).append(",");
                    continue;
                }
                if (jv.isArray()) {
                    json.append(deserialize(jv.getArray())).append(",");
                    continue;
                }
                json.append(jv.getJsonString()).append(",");
            }
        }
        json.deleteCharAt(json.length() - 1);
        json.append("]");
        return json.toString();
    }

}
