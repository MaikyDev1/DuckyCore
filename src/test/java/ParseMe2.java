import lombok.Getter;
import net.maikydev.duckycore.data.json.annotations.IgnoreParameter;
import net.maikydev.duckycore.data.json.annotations.JsonParameter;

@Getter
public class ParseMe2 {

    private int testInt;
    private float testFloat;
    private double testDouble;
    private long testLong;
    private boolean testBoolean;

    @JsonParameter("test_string")
    private String string;

    private Integer empty;

    @IgnoreParameter
    private String ignored = "unchanged";


    @Override
    public String toString() {
        return "ParseMe2{" +
                "testInt=" + testInt +
                ", testFloat=" + testFloat +
                ", testDouble=" + testDouble +
                ", testLong=" + testLong +
                ", testBoolean=" + testBoolean +
                ", string='" + string + '\'' +
                ", empty=" + empty +
                ", ignored='" + ignored + '\'' +
                '}';
    }
}
