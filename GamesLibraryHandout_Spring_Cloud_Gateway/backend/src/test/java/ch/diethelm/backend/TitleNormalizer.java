package ch.diethelm.backend;

import java.util.Locale;

public class TitleNormalizer {

    public static String normalize(String title) {
        title = title.trim().replaceAll("\\s+", " ");
        title = title.substring(0, 1).toUpperCase(Locale.ROOT) + title.substring(1);

        return title;
    }
}
