import net.maikydev.duckycore.data.json.annotations.IgnoreParameter;
import net.maikydev.duckycore.data.json.annotations.JsonConfiguration;
import net.maikydev.duckycore.data.json.annotations.JsonParameter;

@JsonConfiguration
public class ParseMe {
    @IgnoreParameter
    private int testInt;
    private float testFloat = 0.1f;
    private Double testDouble = 0.33123;
    private long longggggggg = 1233123;
    @JsonParameter("test_string")
    private String string = "HAI DE AICI";
    private String empty;
    private Boolean thisIsFalse = false;
}
