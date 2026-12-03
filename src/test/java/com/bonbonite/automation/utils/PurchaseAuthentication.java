
package com.bonbonite.automation.utils;

import com.bonbonite.automation.models.LoginCredentials;
import com.bonbonite.automation.models.PurchaseInformation;

public final class PurchaseAuthentication {

    private PurchaseAuthentication() {
    }

    public static LoginCredentials credentials() {

        PurchaseInformation information = PurchaseTestData.load();

        String identificationAlias = information
                .getAuthentication()
                .getIdentificationAlias();

        String passwordAlias = information
                .getAuthentication()
                .getPasswordAlias();

        return LoginTestData.resolve(
                identificationAlias,
                passwordAlias
        );
    }
}
