package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;
import net.maikydev.duckycore.data.json.DuckyJson;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

public class JsonArray implements JsonEntity {
    @Getter
    private ArrayList<JsonObject> objects;

    @Deprecated
    public static JsonArray newJsonArray() {
        JsonArray jo = new JsonArray();
        jo.objects = new ArrayList<>();
        return jo;
    }

    public static JsonArray build() {
        JsonArray jo = new JsonArray();
        jo.objects = new ArrayList<>();
        return jo;
    }

    @Deprecated
    public JsonArray addValues(Object... objs) {
        for (Object o : objs) {
            objects.add(JsonObject.build().addNewField(null, o));
        }
        return this;
    }

    public JsonArray add(Object... objs) {
        for (Object o : objs) {
            objects.add(JsonObject.build().addNewField(null, o));
        }
        return this;
    }

    public JsonArray addCollection(Collection<?> collection) {
        for (Object o : collection) {
            objects.add(JsonObject.build().addNewField(null, o));
        }
        return this;
    }

    public JsonArray addSet(Set<Object> set) {
        for (Object o : set) {
            objects.add(JsonObject.build().addNewField(null, o));
        }
        return this;
    }

    public JsonObject getAt(int pos) {
        if (objects == null) return null;
        if (objects.size() <= pos) return null;
        return objects.get(pos);
    }

    public String getStringAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findString(null);
    }

    public Integer getIntegerAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findInteger(null);
    }

    public Double getDoubleAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findDouble(null);
    }

    public Boolean getBooleanAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findBoolean(null);
    }


    public JsonObject getObjectAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findObject(null);
    }

    public JsonArray getArrayAt(int pos) {
        JsonObject found = getAt(pos);
        if (found == null) return null;
        return found.findArray(null);
    }

    public Collection<String> stringList() {
        return objects.stream().map(o -> o.findString(null)).collect(Collectors.toList());
    }

    public Collection<Integer> integerList() {
        return objects.stream().map(o -> o.findInteger(null)).collect(Collectors.toList());
    }

    public Collection<Double> doubleList() {
        return objects.stream().map(o -> o.findDouble(null)).collect(Collectors.toList());
    }

    public Collection<JsonObject> objectList() {
        return objects.stream().map(o -> o.findObject(null)).collect(Collectors.toList());
    }

    public Collection<JsonArray> arrayList() {
        return objects.stream().map(o -> o.findArray(null)).collect(Collectors.toList());
    }

    public Collection<Boolean> booleanList() {
        return objects.stream().map(o -> o.findBoolean(null)).collect(Collectors.toList());
    }

    public int size() {
        return objects.size();
    }

    public String stringify() {
        return DuckyJson.asString(this);
    }

    @Override
    public String toString() {
        return DuckyJson.asString(this);
    }

}
