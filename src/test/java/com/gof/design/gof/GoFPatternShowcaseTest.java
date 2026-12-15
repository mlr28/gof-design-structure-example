package com.gof.design.gof;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GoFPatternShowcaseTest {

    @Test
    void shouldProvideExamplesForAllGoFPatterns() {
        Map<String, String> examples = GoFPatternShowcase.runAll();

        assertEquals(23, examples.size());
        assertFalse(examples.containsValue(null));
        assertFalse(examples.values().stream().anyMatch(String::isBlank));
    }
}
