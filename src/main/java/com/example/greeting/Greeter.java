package com.example.greeting;

/**
 * Builds greeting messages for the command-line application.
 */
public final class Greeter {

    private static final String DEFAULT_NAME = "World";

    private Greeter() {
    }

    /**
     * Returns a greeting for the supplied name.
     *
     * @param name the name to greet; blank or {@code null} falls back to "World"
     * @return a greeting such as {@code Hello, Alice!}
     */
    public static String greet(String name) {
        String normalized = name == null ? "" : name.trim();
        if (normalized.isEmpty()) {
            normalized = DEFAULT_NAME;
        }
        return "Hello, " + normalized + "!";
    }
}
