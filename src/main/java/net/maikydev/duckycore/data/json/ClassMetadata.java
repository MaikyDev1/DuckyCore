package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.annotations.IgnoreParameter;
import net.maikydev.duckycore.data.json.annotations.JsonParameter;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import net.maikydev.duckycore.data.json.objects.JsonValue;
import net.maikydev.duckycore.data.text.Convertor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

class ClassMetadata {

    private final List<ParameterMetadata> parameters = new ArrayList<>();
    private final Class<?> original;

    private ClassMetadata(Class<?> original) {
        this.original = original;
    }

    protected static ClassMetadata inspect(Class<?> clazz) {
        ClassMetadata metadata = new ClassMetadata(clazz);
        if (clazz.getPackageName().startsWith("java.")) {
            return metadata;
        }
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(IgnoreParameter.class))
                continue;

            String name;

            if (field.isAnnotationPresent(JsonParameter.class)) {
                name = field.getAnnotation(JsonParameter.class).value();
            } else {
                name = field.getName()
                        .replaceAll("([a-z])([A-Z])", "$1_$2")
                        .toLowerCase();
            }

            if (name == null || name.length() <= 1)
                continue;

            if (!field.trySetAccessible())
                continue;

            metadata.parameters.add(new ParameterMetadata(field, name));
        }

        return metadata;
    }

    protected JsonObject applyTo(Object object)
            throws IllegalAccessException {

        if (object.getClass() != original)
            return null;

        JsonObject json = JsonObject.build();

        for (ParameterMetadata param : parameters) {
            Object content = param.getField().get(object);

            json.add(param.getJsonName(), serializeValue(content));
        }

        return json;
    }

    protected void applyFrom(JsonObject json, Object object) throws IllegalAccessException {

        for (ParameterMetadata param : parameters) {
            JsonValue value = json.findKey(param.getJsonName());

            if (value == null)
                continue;

            Field field = param.getField();

            Object converted = DuckyJson.convertValue(
                    value,
                    field.getType()
            );

            if (converted != null || !field.getType().isPrimitive()) {
                field.set(object, converted);
            }
        }
    }

    private static Object serializeValue(Object value) throws IllegalAccessException {
        if (value == null)
            return null;

        Class<?> clazz = value.getClass();

        if (clazz == String.class
                || clazz == Boolean.class
                || clazz == Character.class
                || Number.class.isAssignableFrom(clazz)) {
            return value;
        }

        if (clazz.isEnum())
            return ((Enum<?>) value).name();

        // Handle collections, arrays and maps here.

        return ClassMetadata.inspect(clazz).applyTo(value);
    }

}
