
package com.bonbonite.automation.tasks;

import com.bonbonite.automation.models.RegisterInformation;
import com.bonbonite.automation.userinterfaces.LoginPage;
import com.bonbonite.automation.userinterfaces.RegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrationForm implements Task {

    private final RegisterInformation information;

    public RegistrationForm(RegisterInformation information) {
        this.information = information;
    }

    public static RegistrationForm withInformation(RegisterInformation information) {
        return instrumented(RegistrationForm.class, information);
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
                ).forNoMoreThan(10).seconds(),

                Enter.theValue(information.getUserId())
                        .into(RegistrationPage.USER_ID),

                Enter.theValue(information.getUserName())
                        .into(RegistrationPage.USER_NAME),

                Enter.theValue(information.getUserLastName())
                        .into(RegistrationPage.USER_LAST_NAME),

                Enter.theValue(information.getUserEmail())
                        .into(RegistrationPage.USER_EMAIL),

                Enter.theValue(information.getUserPassword())
                        .into(RegistrationPage.USER_PASSWORD),

                Enter.theValue(information.getConfirmPassword())
                        .into(RegistrationPage.CONFIRM_PASSWORD),

                Click.on(RegistrationPage.PRIVACY_POLICY),

                Click.on(RegistrationPage.REGISTER_BUTTON)
        );
    }
}
