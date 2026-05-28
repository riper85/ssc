package encoding;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EncoderTest {

    @ParameterizedTest
    @CsvSource({
            "aaaabbbccc, a4b3c3",
            "abbbcdddd, a1b3c1d4",
            "wwwwaaadexxxxxx, w4a3d1e1x6",
            "a, a1",
            "abcd, a1b1c1d1",
            "'', ''"
    })
    void shouldEncodeStringCorrectly(String input, String expected) {

        String actual = Encoder.encode(input);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnEmptyStringForNullInput() {

        String actual = Encoder.encode(null);

        assertEquals("", actual);
    }
}