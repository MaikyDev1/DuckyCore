import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import net.maikydev.duckycore.data.json.objects.JsonValue;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class ObjectToJson {

    @Test
    void LoadSimpleTest() {
        TestObject a = new TestObject();
        a.setTestFloat(102232452345234f);
        a.setTestInt(112);
        a.setTestBoolean(false);
        a.setString("EXAMPLE");
        JsonObject object = DuckyJson.toJsonObject(a);
        JsonValue floatValue = object.findKey("test_float");
        assertNotNull(floatValue.getFloat());
        assertEquals(102232452345234f, floatValue.getFloat(), 0);
        assertNull(floatValue.getInteger());
        JsonValue intValue = object.findKey("test_int");
        assertNotNull(intValue.getInteger());
        assertEquals(112, intValue.getInteger(), 0);
        assertEquals(112, intValue.getLong(), 0);
        assertEquals("EXAMPLE", object.findString("test_string"));
        assertNull(object.findString("string"));
        assertNull(object.findKey("ignored"));
    }

}
