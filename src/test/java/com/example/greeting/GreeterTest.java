package com.example.greeting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class GreeterTest {

    @Test
    void greetsTheGivenName() {
        assertEquals("Hello, Alice!", Greeter.greet("Alice"));
    }

    @Test
    void trimsLeadingAndTrailingWhitespace() {
        assertEquals("Hello, Bob!", Greeter.greet("  Bob  "));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void fallsBackToWorldForBlankNames(String name) {
        assertEquals("Hello, World!", Greeter.greet(name));
    }
}
