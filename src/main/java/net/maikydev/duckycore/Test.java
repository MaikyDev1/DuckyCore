package net.maikydev.duckycore;

import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonObject;

public class Test {

    public static void main(String[] args) {
        String json = "{\"id\":123,\"bigId\":1234567890123,\"price\":19.99,\"active\":true,\"deleted\":false,\"name\":\"John\",\"empty\":null,\"tags\":[\"java\",\"json\"],\"address\":{\"city\":\"Bucharest\",\"zip\":12345}}";
        JsonObject object = DuckyJson.toJsonObject(json);
        JsonObject object = JsonObject.build().add("id", 123)
                .add("test", JsonObject.build().add("inside_test", true))
                .add("array", JsonArray.build().add("dog", "cat"));
        object.addArray("array").add(1,2,3,4);
        System.out.println(object.toString());
    }

}
