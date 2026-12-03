
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.PurchaseInformation;
import com.fasterxml.jackson.databind.JsonNode;

public final class PurchaseTestData {

    private static final String FILE_NAME =
            "testdata/purchase-data.json";

    private PurchaseTestData() {
    }

    public static PurchaseInformation load() {

        JsonNode root = JsonTestDataReader.read(FILE_NAME);
        JsonNode purchaseNode = root.path("purchase");

        if (purchaseNode.isMissingNode() || purchaseNode.isNull()) {
            throw new IllegalStateException(
                    "No se encontró la sección 'purchase' en "
                            + FILE_NAME
            );
        }

        PurchaseInformation information =
                JsonTestDataReader.convert(
                        purchaseNode,
                        PurchaseInformation.class
                );

        validate(information);

        return information;
    }

    private static void validate(PurchaseInformation information) {

        if (information.getAuthentication() == null) {
            throw new IllegalStateException(
                    "Falta la sección de autenticación en los datos de compra."
            );
        }

        if (information.getProduct() == null) {
            throw new IllegalStateException(
                    "Falta la sección del producto en los datos de compra."
            );
        }

        requireValue(
                information.getAuthentication().getIdentificationAlias(),
                "identificationAlias"
        );

        requireValue(
                information.getAuthentication().getPasswordAlias(),
                "passwordAlias"
        );

        requireValue(
                information.getProduct().getName(),
                "product.name"
        );

        if (information.getProduct().getQuantity() <= 0) {
            throw new IllegalStateException(
                    "La cantidad del producto debe ser mayor que cero."
            );
        }
    }

    private static void requireValue(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "El campo '" + fieldName + "' no puede estar vacío."
            );
        }
    }
}
