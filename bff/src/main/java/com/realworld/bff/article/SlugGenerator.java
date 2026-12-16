package com.realworld.bff.article;

import java.util.Locale;

public final class SlugGenerator {

    private SlugGenerator() {
    }

    public static String from(String title) {
        return title.toLowerCase(Locale.ROOT)
                .replaceAll("[^\\p{L}\\p{N}]+", "-")
                .replaceAll("^-|-$", "");
    }
}