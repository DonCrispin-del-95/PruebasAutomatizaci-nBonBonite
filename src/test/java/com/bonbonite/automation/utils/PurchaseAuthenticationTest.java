
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.LoginCredentials;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PurchaseAuthenticationTest {

    @Test
    void shouldResolveCredentialsFromPurchaseJson() {

        // Act
        LoginCredentials credentials =
                PurchaseAuthentication.credentials();

        // Assert
        assertThat(credentials).isNotNull();
        assertThat(credentials.getIdentificationNumber())
                .isNotBlank();
        assertThat(credentials.getPassword())
                .isNotBlank();
    }
}
