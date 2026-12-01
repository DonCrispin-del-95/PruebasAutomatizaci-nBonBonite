
package com.bonbonite.automation.tasks;

import com.bonbonite.automation.models.LoginCredentials;
import com.bonbonite.automation.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Login implements Task {

    private final LoginCredentials credentials;

    public Login(LoginCredentials credentials) {
        this.credentials = credentials;
    }

    public static Login withCredentials(LoginCredentials credentials) {
        return instrumented(Login.class, credentials);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(
                        LoginPage.IDENTIFICATION_NUMBER,
                        WebElementStateMatchers.isVisible()
                ).forNoMoreThan(10).seconds(),

                Enter.theValue(credentials.getIdentificationNumber())
                        .into(LoginPage.IDENTIFICATION_NUMBER),

                Enter.theValue(credentials.getPassword())
                        .into(LoginPage.PASSWORD),

                WaitUntil.the(
                        LoginPage.LOGIN_BUTTON,
                        WebElementStateMatchers.isEnabled()
                ).forNoMoreThan(10).seconds(),

                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
