package com.gof.design.structural.flyweightPattern;

import java.util.HashMap;
import java.util.Map;

public class FlyweightDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        GlyphFactory factory = new GlyphFactory();
        Glyph a1 = factory.get('A');
        Glyph a2 = factory.get('A');
        return "shared=" + (a1 == a2) + ",char=" + a1.value;
    }

    private static final class Glyph {
        private final char value;

        private Glyph(char value) {
            this.value = value;
        }
    }

    private static final class GlyphFactory {
        private final Map<Character, Glyph> cache = new HashMap<>();

        private Glyph get(char value) {
            return cache.computeIfAbsent(value, Glyph::new);
        }
    }
}
