
package com.bonbonite.automation.questions;

import com.bonbonite.automation.userinterfaces.AccountPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationResult implements Question<Boolean> {

    private static final Duration WAIT_TIMEOUT =
            Duration.ofSeconds(10);

    private RegistrationResult() {
    }

    public static RegistrationResult isSuccessful() {
        return new RegistrationResult();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebDriverWait wait = new WebDriverWait(
                driver,
                WAIT_TIMEOUT
        );

        wait.until(
                ExpectedConditions.visibilityOf(
                        AccountPage.WELCOME_MESSAGE.resolveFor(actor)
                )
        );

        return AccountPage.WELCOME_MESSAGE.resolveFor(actor).isVisible();
    }
}
