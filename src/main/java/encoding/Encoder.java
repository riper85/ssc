package encoding;

import java.util.Objects;

public class Encoder {

    public static String encode(String input) {
        if (Objects.isNull(input) || input.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i - 1) == input.charAt(i)) {
                count++;
            } else {
                result.append(input.charAt(i - 1))
                        .append(count);
                count = 1;
            }
        }

        result.append(input.charAt(input.length() - 1))
                .append(count);

        return result.toString();
    }
}
