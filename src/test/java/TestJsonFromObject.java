import net.maikydev.duckycore.data.json.DuckyJson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestJsonFromObject {

    public static void main(String[] args) {
        List<ParseMe> list = Arrays.asList(new ParseMe(), new ParseMe(), new ParseMe());
        System.out.println(DuckyJson.toJsonArray(list));
    }

}
