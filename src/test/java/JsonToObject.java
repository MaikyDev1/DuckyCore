import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class JsonToObject {

    @Test
    void shouldDeserializePrimitiveAndWrapperTypes() {
        JsonObject json = JsonObject.build();

        json.add("test_int", 123);
        json.add("test_float", 0.5f);
        json.add("test_double", 0.33123);
        json.add("test_long", 999999L);
        json.add("test_boolean", true);
        json.add("test_string", "HAI DE AICI");

        ParseMe2 result = DuckyJson.fromJsonToObject(json, ParseMe2.class);
        assertNotNull(result);
        assertEquals(123, result.getTestInt());
        assertEquals(999999L, result.getTestLong());
        assertTrue(result.isTestBoolean());
        assertEquals("HAI DE AICI", result.getString());
    }

    @Test
    void shouldIgnoreNullForPrimitiveFields() {
        JsonObject json = JsonObject.build();
        json.add("test_int", null);

        ParseMe2 result = DuckyJson.fromJsonToObject(json, ParseMe2.class);

        assertEquals(0, result.getTestInt());
    }

    @Test
    void shouldDeserializeAnnotatedFields() {
        JsonObject json = JsonObject.build();
        json.add("test_string", "Custom name");

        ParseMe2 result = DuckyJson.fromJsonToObject(json, ParseMe2.class);

        assertEquals("Custom name", result.getString());
    }

    @Test
    void shouldIgnoreIgnoredFields() {
        JsonObject json = JsonObject.build();
        json.add("ignored", "modified");

        ParseMe2 result = DuckyJson.fromJsonToObject(json, ParseMe2.class);

        assertEquals("unchanged", result.getIgnored());
    }

}
