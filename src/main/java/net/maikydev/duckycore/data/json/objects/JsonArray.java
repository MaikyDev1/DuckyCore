package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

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

    public JsonArray addCollection(Collection<Object> collection) {
        for (Object o : collection) {
            objects.add(JsonObject.newJsonObject().addNewField(null, o));
        }
        return this;
    }

    public JsonArray addSet(Set<Object> set) {
        for (Object o : set) {
            objects.add(JsonObject.newJsonObject().addNewField(null, o));
        }
        return this;
    }
}
