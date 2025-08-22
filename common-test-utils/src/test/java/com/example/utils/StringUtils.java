package com.example.utils;

/**
 * A utility class with helper methods for testing strings.
 * This class lives in src/test/java and will be shared via a test-jar.
 */
public final class StringUtils {

    private StringUtils() {
        // Prevent instantiation
    }

    /**
     * A simple utility method to make a string uppercase for testing purposes.
     * @param input The string to format.
     * @return A formatted string for test assertions.
     */
    public static String formatForTest(String input) {
        if (input == null || input.isEmpty()) {
            return "EMPTY";
        }
        return "TEST_" + input.toUpperCase();
    }
}