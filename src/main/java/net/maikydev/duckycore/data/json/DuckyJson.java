package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonEntity;
import net.maikydev.duckycore.data.json.objects.JsonObject;

public class DuckyJson {

    public static String deserialization(JsonEntity json) {
        if (json instanceof JsonArray)
            return JsonDeserialization.deserialize((JsonArray) json);
        return JsonDeserialization.deserialize((JsonObject) json);
    }

    public static JsonEntity serialization(String json) {
        return JsonSerialization.parse(json);
    }

}
