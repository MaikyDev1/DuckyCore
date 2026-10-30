package net.maikydev.duckycore.data.text;

public class Convertor {
    public static String toSnakeCase(String input) {
        if (input == null || input.isEmpty())
            return input;

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);

            if (Character.isUpperCase(current)) {
                if (i > 0)
                    result.append('_');

                result.append(Character.toLowerCase(current));
            } else {
                result.append(current);
            }
        }

        return result.toString();
    }
}
