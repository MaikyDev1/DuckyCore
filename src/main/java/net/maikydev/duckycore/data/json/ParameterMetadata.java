package net.maikydev.duckycore.data.json;

import java.lang.reflect.Field;

final class ParameterMetadata {

    private final Field field;
    private final String jsonName;

    ParameterMetadata(Field field, String jsonName) {
        this.field = field;
        this.jsonName = jsonName;
    }

    Field getField() {
        return field;
    }

    String getJsonName() {
        return jsonName;
    }
}