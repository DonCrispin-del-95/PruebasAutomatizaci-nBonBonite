
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.RegisterInformation;

import java.util.Map;

public final class RegisterTestData {

    private static final Map<String, String> REGISTRATION_ALIASES = Map.of(
            "CEDULA_REGISTRO", "bonbonite.register.cedula",
            "NOMBRES_REGISTRO", "bonbonite.register.names",
            "APELLIDOS_REGISTRO", "bonbonite.register.lastnames",
            "CORREO_REGISTRO", "bonbonite.register.email",
            "PASSWORD_REGISTRO", "bonbonite.register.password",
            "CONFIRM_PASSWORD_REGISTRO", "bonbonite.register.confirm.password"
    );

    private RegisterTestData() {
        // Utility class.
    }

    public static RegisterInformation resolve(Map<String, String> data) {

        if (data == null) {
            throw new IllegalArgumentException(
                    "La información de registro no puede ser nula."
            );
        }

        String userId = resolveAlias(
                getRequiredAlias(data, "ID")
        );

        String userName = resolveAlias(
                getRequiredAlias(data, "NAME")
        );

        String userLastName = resolveAlias(
                getRequiredAlias(data, "LASTNAME")
        );

        String userEmail = resolveAlias(
                getRequiredAlias(data, "EMAIL")
        );

        String userPassword = resolveAlias(
                getRequiredAlias(data, "PASSWORD")
        );

        String confirmPassword = resolveAlias(
                getRequiredAlias(data, "CONFIRM_PASSWORD")
        );

        return new RegisterInformation(
                userId,
                userName,
                userLastName,
                userEmail,
                userPassword,
                confirmPassword
        );
    }

    private static String getRequiredAlias(
            Map<String, String> data,
            String column
    ) {

        if (!data.containsKey(column)) {
            throw new IllegalArgumentException(
                    "Falta la columna obligatoria en la DataTable: " + column
            );
        }

        return TestDataValidator.requireAlias(
                data.get(column),
                "alias de la columna " + column
        );
    }

    private static String resolveAlias(String alias) {

        String propertyKey = REGISTRATION_ALIASES.get(alias);

        if (propertyKey == null) {
            throw new IllegalArgumentException(
                    "Alias de registro no reconocido: " + alias
            );
        }

        return TestConfiguration.getRequiredProperty(propertyKey);
    }
}
