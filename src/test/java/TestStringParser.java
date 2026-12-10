import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.Assert.*;

public class TestStringParser {

    @Test
    void sanityCheck() {
        JsonObject o = DuckyJson.toJsonObject("{\"name\":\"Ducky\",\"active\":true,\"age\":25,\"score\":98.5,\"id\":123456789,\"address\":{\"city\":\"Focsani\"},\"tags\":[\"java\",\"json\"]}");
        // String
        assertEquals("Ducky", o.findString("name"));

        // Boolean
        assertEquals(true, o.findBoolean("active"));
        // Integer
        assertEquals(25, o.findInteger("age"), 0);

        // Double
        assertEquals(98.5, o.findDouble("score"), 0);

        // Long
        assertEquals(123456789L, o.findLong("id"), 0);

        // Object
        assertNotNull(o.findObject("address"));
        assertEquals("Focsani", o.findObject("address").findString("city"));
        assertEquals("Focsani", o.findString("address.city"));

        // Array
        assertNotNull(o.findArray("tags"));
        assertEquals(2, o.findArray("tags").size());

        // Key (JsonValue)
        assertNotNull(o.findKey("name"));

        // Missing keys should return null
        assertNull(o.findString("missing"));
        assertNull(o.findBoolean("missing"));
        assertNull(o.findInteger("missing"));
        assertNull(o.findDouble("missing"));
        assertNull(o.findLong("missing"));
        assertNull(o.findObject("missing"));
        assertNull(o.findArray("missing"));
        assertNull(o.findKey("missing"));
    }

    @Test
    void arrayTest() {
        JsonObject array = DuckyJson.toJsonObject("{\"categories\":[{\"title\":\"Getting started\",\"slug\":\"getting-started\",\"icon\":\"rocket\",\"frontend_order\":0,\"pages\":[{\"title\":\"Introduction\",\"slug\":\"introduction\",\"icon\":\"book\",\"frontend_order\":0,\"elements\":[]},{\"title\":\"Installation\",\"slug\":\"installation\",\"icon\":\"download\",\"frontend_order\":1,\"elements\":[{\"id\":\"80e1528f-7591-4e9c-912a-09d8e53215cb\",\"type\":\"heading\",\"frontend_order\":0,\"params\":\"{\"value\":\"Install\"}\",\"parent_id\":null},{\"id\":\"5491f123-c504-4ad4-b9e5-2e4a3071899d\",\"type\":\"text\",\"frontend_order\":1,\"params\":\"{\"value\":\"Run npm install.\"}\",\"parent_id\":null}]}]}]}");
        System.out.println(array);
        assertNotNull(array);
    }

}
