package net.maikydev.duckycore;

import net.maikydev.duckycore.data.json.DuckyJson;
import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonObject;

public class Test {

    public static void main(String[] args) {
        String json = "    {     \"numbers\"    : {\"zero\":  0,\"a\": -123}}";
        JsonObject test = DuckyJson.toJsonObject(json);
        JsonObject a = JsonObject.build().add("test", 17L).add("array",
                JsonArray.build().add(1,2,3,4,5,6,7,8,9,12,123123,4,-123123,-1233)
                );
        System.out.println(a.findArray("array"));
        for (String array : a.findArray("array").stringList()) {
            System.out.println(array);
        }
    }

}
