
package com.bonbonite.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public final class JsonTestDataReader {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonTestDataReader() {
    }

    public static JsonNode read(String fileName) {

        try (InputStream inputStream = JsonTestDataReader.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (inputStream == null) {
                throw new IllegalArgumentException(
                        "No se encontró el archivo JSON: " + fileName
                );
            }

            return OBJECT_MAPPER.readTree(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Error al leer el archivo JSON: " + fileName,
                    exception
            );
        }
    }
    public static <T> T convert(JsonNode node, Class<T> targetType) {
        try {
            return OBJECT_MAPPER.treeToValue(node, targetType);
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Error al convertir los datos JSON al modelo: "
                            + targetType.getSimpleName(),
                    exception
            );
        }
    }
}
