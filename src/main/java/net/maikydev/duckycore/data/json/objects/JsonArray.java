package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;

import java.util.ArrayList;

public class JsonArray implements JsonEntity {
    @Getter
    private ArrayList<JsonObject> objects;

    public static JsonArray newJsonArray() {
        JsonArray jo = new JsonArray();
        jo.objects = new ArrayList<>();
        return jo;
    }

    public JsonArray addValues(Object... objs) {
        for (Object o : objs) {
            objects.add(JsonObject.newJsonObject().addNewField(null, o));
        }
        return this;
    }
}
