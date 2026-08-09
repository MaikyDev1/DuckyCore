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

    public JsonArray getArray() {
        return isArray() ? (JsonArray) value : null;
    }

    public JsonObject getObject() {
        return isObject() ? (JsonObject) value : null;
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
        if (getBoolean() != null)
            return getBoolean().toString();
        if (getDouble() != null)
            return getDouble().toString();
        if (getInteger() != null)
            return getInteger().toString();
        if (getString() != null)
            return "\"" + getString() + "\"";
        return "";
    }

}
