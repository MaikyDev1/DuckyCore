package net.maikydev.duckycore.data.json;

import net.maikydev.duckycore.data.json.objects.JsonArray;
import net.maikydev.duckycore.data.json.objects.JsonEntity;
import net.maikydev.duckycore.data.json.objects.JsonObject;
import net.maikydev.duckycore.exception.JsonParserException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonParser {

    private int pos = 0;
    private String s;

    protected static JsonEntity parse(String s) {
        JsonParser engine = new JsonParser();
        engine.pos = 0;
        engine.s = s;
        if (s.charAt(0) == '[')
            return engine.parseArray();
        return engine.parseObject();
    }

    private JsonObject parseObject () {
        while (getCurrent() == ' ') {
            pos ++;
        }
        if (getCurrent() == '{')
            pos ++;
        JsonObject json = JsonObject.newJsonObject();
        if (getCurrent() == '}') {
            pos++;
            return json;
        }
        while (pos < s.length() - 1) {
            String key = matchKey();
            while (getCurrent() == ' ') {
                pos ++;
            }
            switch (getCurrent()) {
                case '[':
                    json.addNewField(key, parseArray());
                    break;
                case '{':
                    json.addNewField(key, parseObject());
                    break;
                case '"':
                    json.addNewField(key, parseAnyString());
                    break;
                default:
                    json.addNewField(key, parseAnyNoString());
                    break;
            }
            switch (getCurrent()) {
                case '}':
                    pos++;
                    return json;
                case ',':
                    pos++;
                    break;
            }
        }
        return json;
    }

    private JsonArray parseArray () {
        while (getCurrent() == ' ') {
            pos ++;
        }
        if (getCurrent() == '[')
            pos ++;
        JsonArray json = JsonArray.newJsonArray();
        if (getCurrent() == ']') {
            pos++;
            return json;
        }
        while (pos < s.length() - 1) {
            switch (getCurrent()) {
                case '[':
                    json.addValues(parseArray());
                    break;
                case '{':
                    json.addValues(parseObject());
                    break;
                case '"':
                    json.addValues(parseAnyString());
                    break;
                default:
                    json.addValues(parseAnyNoString());
                    break;
            }
            switch (getCurrent()) {
                case ']':
                    pos++;
                    return json;
                case ',':
                    pos++;
                    break;
            }
        }
        return json;
    }

//    =========== BUILDER ========

    private final Pattern KEY_PATTERN = Pattern.compile("\\s*\"([^\"]+)\"\\s*:");
    private String matchKey() {
        Matcher matcher = KEY_PATTERN.matcher(s.substring(pos));
        if (!matcher.find())
            throw new JsonParserException("Wrong Key!");

        pos += matcher.group().length();
        return matcher.group(1);
    }

    private char getCurrent() {
        if (pos >= s.length() - 1)
            return s.charAt(s.length() - 1);
        return s.charAt(pos);
    }

    private final Pattern STRING_PATTERN = Pattern.compile("\"(.*?[^\\\\])\"[,}\\]]");
    private String parseAnyString() {
        while (getCurrent() == ' ') {
            pos ++;
        }
        Matcher matcher = STRING_PATTERN.matcher(s.substring(pos));
        if (!matcher.find())
            throw new JsonParserException("Json parser failed!");
        pos += matcher.group().length() - 1;
        return matcher.group(1);
    }

    private final Pattern NON_STRING_OBJECTS = Pattern.compile("(true|false|null|-?\\d+\\.?\\d*)\\|");
    private Object parseAnyNoString() {
        while (getCurrent() == ' ') {
            pos ++;
        }
        if (pos >= s.length() - 1)
            throw new JsonParserException("INVALID POSITION");
        // Here we are doing a small change, the first "," will be replaced with a different character, so the
        // mather will not go intended value, I am not using split because of the overhead.
        Matcher matcher = NON_STRING_OBJECTS.matcher(s.substring(pos).replaceFirst("[,}\\]]", "|"));
        if (!matcher.find())
            throw new JsonParserException("Json parser failed!");
        pos += matcher.group().length() - 1;
        switch (matcher.group(1)) {
            case "true":
                return true;
            case "false":
                return false;
            case "null":
                return null;
            default:
                String value = matcher.group(1);
                try {
                    long n = Long.parseLong(value);
                    return n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE
                            ? (int) n
                            : n;
                } catch (NumberFormatException ignored) {
                    try {
                        return Double.parseDouble(value);
                    } catch (NumberFormatException ignored2) {
                        return value;
                    }
                }
        }
    }

}
