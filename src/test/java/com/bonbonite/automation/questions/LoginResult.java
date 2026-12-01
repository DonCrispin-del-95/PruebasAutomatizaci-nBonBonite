
package com.bonbonite.automation.questions;

import com.bonbonite.automation.userinterfaces.AccountPage;
import com.bonbonite.automation.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginResult implements Question<String> {

    private static final int WAIT_TIMEOUT_SECONDS = 10;

    public static LoginResult value() {
        return new LoginResult();
    }

    @Override
    public String answeredBy(Actor actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(WAIT_TIMEOUT_SECONDS)
        );

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOf(
                        AccountPage.WELCOME_MESSAGE.resolveFor(actor)
                ),
                ExpectedConditions.visibilityOf(
                        LoginPage.INVALID_CREDENTIALS_MESSAGE.resolveFor(actor)
                )
        ));

        if (AccountPage.WELCOME_MESSAGE.resolveFor(actor).isVisible()) {
            return "ACCESO_EXITOSO";
        }

        if (LoginPage.INVALID_CREDENTIALS_MESSAGE.resolveFor(actor).isVisible()) {
            return "CREDENCIALES_INVALIDAS";
        }

        throw new AssertionError(
                "No se identificó el resultado del inicio de sesión."
        );
    }
}
