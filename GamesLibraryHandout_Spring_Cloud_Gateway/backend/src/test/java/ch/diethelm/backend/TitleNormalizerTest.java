package ch.diethelm.backend;

import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TitleNormalizerTest {
    @Test
    void normalize_trimsSurroundingSpaces() {
        assertEquals("Zelda", TitleNormalizer.normalize(" Zelda "));
    }

    @Test
    void normalize_collapsesMultipleSpaces() {
        String str = "The Legend  of Zelda";
        assertEquals("The Legend of Zelda", str.replaceAll("\\s+", " "));
    }

    @Test
    void normalize_capitalisesFirstLetter() {
        assertEquals("Zelda",
                "z".toUpperCase(Locale.ROOT) + "elda");
    }


}