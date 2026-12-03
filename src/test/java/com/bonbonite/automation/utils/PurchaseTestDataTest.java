
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.PurchaseInformation;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PurchaseTestDataTest {

    @Test
    void shouldLoadPurchaseInformationFromJson() {

        // Arrange
        PurchaseInformation purchaseInformation = null;

        // Act
        purchaseInformation = PurchaseTestData.load();

        // Assert
        assertThat(purchaseInformation).isNotNull();

        assertThat(purchaseInformation.getAuthentication())
                .isNotNull();

        assertThat(purchaseInformation.getAuthentication()
                .getIdentificationAlias())
                .isEqualTo("CEDULA_VALIDA");

        assertThat(purchaseInformation.getAuthentication()
                .getPasswordAlias())
                .isEqualTo("PASSWORD_VALIDA");

        assertThat(purchaseInformation.getProduct())
                .isNotNull();

        assertThat(purchaseInformation.getProduct().getName())
                .isNotBlank();

        assertThat(purchaseInformation.getProduct().getQuantity())
                .isPositive();
    }
}
