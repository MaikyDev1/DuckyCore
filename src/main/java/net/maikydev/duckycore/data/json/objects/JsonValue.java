package net.maikydev.duckycore.data.json.objects;

import lombok.Getter;
import net.maikydev.duckycore.data.json.DuckyJson;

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

    public boolean isJavaObject() {
        if (value == null)
            return false;

        Class<?> clazz = value.getClass();

        return !clazz.isPrimitive()
                && !clazz.isArray()
                && !clazz.isEnum()
                && !clazz.getName().startsWith("java.")
                && !clazz.getName().startsWith("javax.")
                && !clazz.getName().startsWith("net.maikydev.duckycore.data.json.");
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

    public boolean isFloat() {
        return value instanceof Float;
    }

    public Float getFloat() {
        return value instanceof Float ? (Float) value : null;
    }

    public JsonArray getArray() {
        return isArray() ? (JsonArray) value : null;
    }

    public JsonObject getObject() {
        return isObject() ? (JsonObject) value : null;
    }

    public Object getJavaObject() {
        return value;
    }

    public Long getLong() {
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        return null;
    }

    public Double getDouble() {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        return null;
    }

    public Integer getInteger() {
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return null;
    }

    public String getString() {
        if (value instanceof String)
            return value.toString();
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
        if (isFloat())
            return getFloat().toString();
        if (isInteger())
            return getInteger().toString();
        if (isString())
            return "\"" + getString() + "\"";
        if (isJavaObject()) {
            JsonObject object = DuckyJson.toJsonObject(value);
            if (object != null)
                return object.toString();
        }
        return "null";
    }

}
