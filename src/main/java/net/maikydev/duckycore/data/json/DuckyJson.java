package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonEntity;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import net.maikydev.duckycore.data.json.objects.JsonValue;

import java.util.List;

public class DuckyJson {

    public final static ClassValue<ClassMetadata> CACHE = new ClassValue<>() {
        @Override
        protected ClassMetadata computeValue(Class<?> type) {
            return ClassMetadata.inspect(type);
        }
    };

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
     * This is the operation to turn a String into a JsonObject
     * @param string any valid JSON object string.
     * @implNote Use #toJsonArray if you need to turn a string into an array.
     * @return the parsed object or null if failed.
     */
    public static JsonObject toJsonObject(String string) {
        JsonEntity entity = JsonParser.parse(string);
        if (entity instanceof JsonObject) return (JsonObject) entity;
        return null;
    }

    /**
     * This is used to turn a Java object with all its parameters into a JSON Object.
     * For a better conversion read the documentations of IgnoreParameter, JsonConfiguration and JsonParameter
     * @param object A java object with parameters.
     * @implNote Due to a limited number of objects a CACHE is used to save the object metadata for faster run time.
     * @return The JSON Object representing the params.
     */
    public static JsonObject toJsonObject(Object object) {
        try {
            return CACHE.get(object.getClass()).applyTo(object);
        } catch (IllegalAccessException e) {
            return null;
        }
    }

    public static JsonArray toJsonArray(String string) {
        return (JsonArray) JsonParser.parse(string);
    }

    /**
     * This is the operation to turn a String or a List into a JsonObject
     * @param list of anything. A java object will be turned into JSON Object
     * @implNote Due to a limited number of objects a CACHE is used to save the object metadata for faster run time.
     * @return The generated JSON array
     */
    public static JsonArray toJsonArray(List<?> list) {
        return JsonArray.build().addCollection(list);
    }

    /**
     * This method will try to fill and object based on its metadata with values from a JSON object.
     * @param json
     * @param clazz
     * @return
     */
    public static <T> T fromJsonToObject(JsonObject json, Class<T> clazz) {
        try {
            T object = clazz.getDeclaredConstructor().newInstance();

            CACHE.get(clazz).applyFrom(json, object);

            return object;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to deserialize " + clazz.getName(), e
            );
        }
    }

    /**
     * Turn the JSON array into a string.
     * @param json
     * @return the JSON String
     */
    public static String asString(JsonArray json) {
        return JsonStringification.toString(json);
    }

    /**
     * Turn the JSON array into a string.
     * @param json
     * @return the JSON String
     */
    public static String asString(JsonObject json) {
        return JsonStringification.toString(json);
    }

    protected static Object convertValue(JsonValue value, Class<?> type) {
        if (value == null)
            return null;

        if (type == String.class) {
            return value.isString() ? value.getString() : null;
        }

        if (type == Integer.class || type == int.class) {
            return value.isInteger() ? value.getInteger() : null;
        }

        if (type == Long.class || type == long.class) {
            return value.isLong() || value.isInteger()
                    ? value.getLong() : null;
        }

        if (type == Float.class || type == float.class) {
            return value.isFloat() ? value.getFloat() : null;
        }

        if (type == Double.class || type == double.class) {
            return value.isDouble() ? value.getDouble() : null;
        }

        if (type == Boolean.class || type == boolean.class) {
            return value.isBoolean() ? value.getBoolean() : null;
        }

        if (type == JsonObject.class) {
            return value.isObject() ? value.getObject() : null;
        }

        if (type == JsonArray.class) {
            return value.isArray() ? value.getArray() : null;
        }

        if (type.isEnum() && value.isString()) {
            try {
                @SuppressWarnings({"unchecked", "rawtypes"})
                Object result = Enum.valueOf(
                        (Class<? extends Enum>) type,
                        value.getString()
                );
                return result;
            } catch (IllegalArgumentException e) {
                return null;
            }
        }

        return null;
    }

}
