package net.maikydev.duckycore.data.yaml;

import java.util.ArrayList;
import java.util.HashMap;

public class YamlNode {

    private YamlNodeType nodeType;
    private HashMap<String, Object> configuration;
    private ArrayList<Object> objects;
    private Object endpoint;

    public static YamlNode newEndpoint() {
        YamlNode node = new YamlNode();
        if (true) {}
        return node;
    }

    public Object getValue() {
        switch (nodeType) {
            case MAP:
                return configuration;
            case ARRAY:
                return objects;
            case ENDPOINT:
                return endpoint;
        }
        return null;
    }

}
