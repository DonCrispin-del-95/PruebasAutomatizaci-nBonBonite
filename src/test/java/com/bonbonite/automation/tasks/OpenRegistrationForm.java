
package com.bonbonite.automation.tasks;

import com.bonbonite.automation.userinterfaces.LoginPage;
import com.bonbonite.automation.userinterfaces.RegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenRegistrationForm implements Task {

    public static OpenRegistrationForm open() {
        return instrumented(OpenRegistrationForm.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(
                        LoginPage.IDENTIFICATION_NUMBER,
                        WebElementStateMatchers.isVisible()
                ).forNoMoreThan(10).seconds(),

                Click.on(RegistrationPage.REGISTRATION_BUTTON),

                WaitUntil.the(
                        RegistrationPage.USER_ID,
                        WebElementStateMatchers.isVisible()
                ).forNoMoreThan(10).seconds()
        );
    }
}
