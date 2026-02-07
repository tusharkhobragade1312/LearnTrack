package com.airtribe.learntrack.util;

public class InputValidator {

    private InputValidator() {
        // prevent instantiation
    }

    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static boolean isValidPositiveNumber(int number) {
        return number > 0;
    }
}
