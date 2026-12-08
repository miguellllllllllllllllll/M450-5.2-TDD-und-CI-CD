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
        String title = "The Legend  of Zelda";
        assertEquals("The Legend of Zelda", TitleNormalizer.normalize(title));
    }

    @Test
    void normalize_capitalisesFirstLetter() {
        assertEquals("Zelda", TitleNormalizer.normalize("zelda"));
    }


}