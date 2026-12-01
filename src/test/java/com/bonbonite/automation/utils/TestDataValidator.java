package com.bonbonite.automation.utils;

public final class TestDataValidator {

    private TestDataValidator() {
        // Utility class.
    }

    public static String requireAlias(
            String alias,
            String parameterName
    ) {

        if (alias == null || alias.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El " + parameterName + " no puede ser nulo ni vacío."
            );
        }

        return alias.trim();
    }
}