package ch.diethelm.backend;

import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TitleNormalizerTest {
    @Test
    void normalize_trimsSurroundingSpaces() throws IllegalArgumentException {
        assertEquals("Zelda", TitleNormalizer.normalize(" Zelda "));
    }

    @Test
    void normalize_collapsesMultipleSpaces() throws IllegalArgumentException {
        assertEquals("The Legend of Zelda", TitleNormalizer.normalize("The Legend  of Zelda"));
    }

    @Test
    void normalize_capitalisesFirstLetter() throws IllegalArgumentException {
        assertEquals("Zelda", TitleNormalizer.normalize("zelda"));
    }

    @Test
    void normalize_emptyInput_throws() {
        assertThrows(IllegalArgumentException.class, () -> TitleNormalizer.normalize(null));
    }


}