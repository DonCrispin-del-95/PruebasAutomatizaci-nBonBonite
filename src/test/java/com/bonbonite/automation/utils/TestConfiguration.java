
package com.bonbonite.automation.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

public final class TestConfiguration {

    private static final Path CONFIG_PATH =
            java.nio.file.Paths.get(
                    System.getProperty("user.dir"),
                    "config",
                    "local.properties"
            );

    private static final Properties PROPERTIES = loadProperties();

    private TestConfiguration() {

    }

    private static Properties loadProperties() {
        Properties properties = new Properties();

        if (!Files.exists(CONFIG_PATH)) {
            throw new IllegalStateException(
                    "No se encontró el archivo de configuración: "
                            + CONFIG_PATH.toAbsolutePath()
            );
        }

        try (var reader = Files.newBufferedReader(
                CONFIG_PATH, StandardCharsets.UTF_8)) {

            properties.load(reader);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "No fue posible cargar el archivo de configuración.",
                    exception
            );
        }

        return properties;
    }

    public static String getRequiredProperty(String key) {

        String value = System.getProperty(key);

        if (isBlank(value)) {
            value = System.getenv(toEnvironmentVariable(key));
        }

        if (isBlank(value)) {
            value = PROPERTIES.getProperty(key);
        }

        if (isBlank(value)) {
            throw new IllegalStateException(
                    "No se encontró una configuración obligatoria: " + key
            );
        }

        return value;
    }

    private static String toEnvironmentVariable(String key) {
        return key.toUpperCase(Locale.ROOT)
                .replace('.', '_')
                .replace('-', '_');
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
