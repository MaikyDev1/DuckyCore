package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;

@Getter
public class JsonValue {
    private final String key;
    private final Object value;

    public JsonValue(String key, Object value) {
        this.key = key;
        this.value = value;
    }

    public boolean isArray() {
        return (value instanceof JsonArray);
    }

    public boolean isObject() {
        return (value instanceof JsonObject);
    }

    public boolean isDouble() {
        return value instanceof Double;
    }

    public boolean isInteger() {
        return value instanceof Integer;
    }

    public boolean isLong() {
        return value instanceof Long;
    }

    public boolean isString() {
        return value instanceof String;
    }

    public boolean isBoolean() {
        return value instanceof Boolean;
    }

    public JsonArray getArray() {
        return isArray() ? (JsonArray) value : null;
    }

    public JsonObject getObject() {
        return isObject() ? (JsonObject) value : null;
    }

    public Long getLong() {
        if (value instanceof Long)
            return (Long) value;
        return null;
    }

    public Double getDouble() {
        if (value instanceof Double)
            return (Double) value;
        return null;
    }

    public Integer getInteger() {
        if (value instanceof Integer)
            return (Integer) value;
        return null;
    }

    public String getString() {
        if (value instanceof String)
            return String.valueOf(value);
        return null;
    }

    public Boolean getBoolean() {
        if (value instanceof Boolean)
            return (Boolean) value;
        return null;
    }

    public String getJsonString() {
        if (value == null)
            return "null";
        if (isLong())
            return String.valueOf(value);
        if (isBoolean())
            return String.valueOf(value);
        if (isDouble())
            return getDouble().toString();
        if (isInteger())
            return getInteger().toString();
        if (isString())
            return "\"" + getString() + "\"";
        return "";
    }

}
