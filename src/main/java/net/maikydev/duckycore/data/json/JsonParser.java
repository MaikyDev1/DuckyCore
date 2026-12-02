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
                case ' ':
                    pos++;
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

    private String matchKey() {
        int start = -1;
        int end = -1;
        int current = pos;
        char at;
        while (true) {
            at = s.charAt(current);
            if (at == ':') {
                break;
            }
            if (at == '"') {
                current += 1;
                if (start == -1) {
                    start = current;
                } else if (end == -1) {
                    end = current - 1;
                }
                continue;
            }
            current += 1;
        }
        pos = current + 1;
        return s.substring(start, end);
    }

    private char getCurrent() {
        if (pos >= s.length() - 1)
            return s.charAt(s.length() - 1);
        return s.charAt(pos);
    }

    private String parseAnyString() {
        // skip to the opening quote
        while (pos < s.length() && s.charAt(pos) != '"') pos++;
        if (pos >= s.length()) throw new JsonParserException("UNTERMINATED STRING");

        int start = ++pos; // first char after the opening quote

        while (pos < s.length()) {
            char c = s.charAt(pos);
            if (c == '\\') {      // escape: skip the next char too
                pos += 2;
                continue;
            }
            if (c == '"') {       // real closing quote
                String result = s.substring(start, pos);
                pos++;            // move past the closing quote
                while (pos < s.length() && isWhitespace(s.charAt(pos))) pos++; // like before, land on , } ]
                return result;
            }
            pos++;
        }
        throw new JsonParserException("UNTERMINATED STRING");
    }

    private Object parseAnyNoString() {
        while (pos < s.length() && isWhitespace(s.charAt(pos))) {
            pos++;
        }

        if (pos >= s.length()) {
            throw new JsonParserException("INVALID POSITION");
        }

        int start = pos;
        int length = s.length();

        while (pos < length) {
            char c = s.charAt(pos);

            if (c == ',' || c == ']' || c == '}' || isWhitespace(c)) {
                break;
            }

            pos++;
        }

        int end = pos;
        int size = end - start;

        if (size == 0) {
            throw new JsonParserException("INVALID VALUE");
        }

        // Literals
        if (size == 4) {
            if (s.startsWith("true", start))
                return true;

            if (s.startsWith("null", start))
                return null;
        }

        if (size == 5 && s.startsWith("false", start))
            return false;

        // Detect floating point
        boolean floating = false;

        for (int i = start; i < end; i++) {
            char c = s.charAt(i);

            if (c == '.' || c == 'e' || c == 'E') {
                floating = true;
                break;
            }
        }

        if (floating) {
            return Double.parseDouble(s.substring(start, end));
        }

        // Integer parsing
        try {
            long n = parseLong(s, start, end);

            return n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE
                    ? (int) n
                    : n;
        } catch (NumberFormatException ignored) {
            return s.substring(start, end);
        }
    }

    private static boolean isWhitespace(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }

    private static long parseLong(String s, int start, int end) {
        long result = 0;
        boolean negative = s.charAt(start) == '-';

        if (negative) {
            start++;
        }

        if (start == end) {
            throw new NumberFormatException();
        }

        while (start < end) {
            char c = s.charAt(start++);

            if (c < '0' || c > '9') {
                throw new NumberFormatException();
            }

            int digit = c - '0';

            if (result < (Long.MIN_VALUE + digit) / 10) {
                throw new NumberFormatException();
            }

            result = result * 10 - digit;
        }

        return negative ? result : -result;
    }


}
