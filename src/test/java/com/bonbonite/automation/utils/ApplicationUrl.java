
package com.bonbonite.automation.utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.util.Optional;

public final class ApplicationUrl {

    private ApplicationUrl() {
    }

    public static String baseUrl() {

        EnvironmentVariables environmentVariables =
                SystemEnvironmentVariables.currentEnvironmentVariables();

        Optional<String> configuredBaseUrl = EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getOptionalProperty("webdriver.base.url");

        return resolveBaseUrl(configuredBaseUrl);
    }

    static String resolveBaseUrl(Optional<String> configuredBaseUrl) {

        String baseUrl = configuredBaseUrl
                .filter(value -> !value.isBlank())
                .orElseThrow(() -> new IllegalStateException(
                        "No se encontró webdriver.base.url en serenity.conf"
                ));

        return baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
    }
}
