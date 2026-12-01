
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.LoginCredentials;

import java.util.Map;

public final class LoginTestData {

    private static final Map<String, String> IDENTIFICATION_ALIASES = Map.of(
            "CEDULA_VALIDA", "bonbonite.login.cedula",
            "CEDULA_INEXISTENTE", "bonbonite.login.cedula.inexistente"
    );

    private static final Map<String, String> PASSWORD_ALIASES = Map.of(
            "PASSWORD_VALIDA", "bonbonite.login.password",
            "PASSWORD_INVALIDA", "bonbonite.login.password.invalida"
    );

    private LoginTestData() {
        // Utility class.
    }

    public static LoginCredentials resolve(
            String identificationAlias,
            String passwordAlias
    ) {

        identificationAlias = TestDataValidator.requireAlias(
                identificationAlias,
                "alias de cédula"
        );

        passwordAlias = TestDataValidator.requireAlias(
                passwordAlias,
                "alias de contraseña"
        );

        String identificationNumber = resolveAlias(
                identificationAlias,
                IDENTIFICATION_ALIASES,
                "Alias de cédula"
        );

        String password = resolveAlias(
                passwordAlias,
                PASSWORD_ALIASES,
                "Alias de contraseña"
        );

        return new LoginCredentials(
                identificationNumber,
                password
        );
    }

    private static String resolveAlias(
            String alias,
            Map<String, String> aliases,
            String aliasType
    ) {

        String propertyKey = aliases.get(alias);

        if (propertyKey == null) {
            throw new IllegalArgumentException(
                    aliasType + " no reconocido: " + alias
            );
        }

        return TestConfiguration.getRequiredProperty(propertyKey);
    }
}
