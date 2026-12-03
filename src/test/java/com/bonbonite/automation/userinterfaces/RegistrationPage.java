

package com.bonbonite.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class RegistrationPage {

    private RegistrationPage() {
    }

    public static final Target REGISTRATION_BUTTON =
            Target.the("botón para abrir el formulario de registro")
                    .located(By.id("show_register"));

    public static final Target USER_ID =
            Target.the("campo de cédula del usuario")
                    .located(By.id("reg_username"));

    public static final Target USER_NAME =
            Target.the("campo de nombres del usuario")
                    .located(By.id("first_name"));

    public static final Target USER_LAST_NAME =
            Target.the("campo de apellidos del usuario")
                    .located(By.id("last_name"));

    public static final Target USER_EMAIL =
            Target.the("campo de correo electrónico")
                    .located(By.id("reg_email"));

    public static final Target USER_PASSWORD =
            Target.the("campo de contraseña")
                    .located(By.id("reg_password"));

    public static final Target CONFIRM_PASSWORD =
            Target.the("campo de confirmación de contraseña")
                    .located(By.id("reg_password2"));

    public static final Target PRIVACY_POLICY =
            Target.the("casilla de política de privacidad")
                    .located(By.name("privacy_policy_reg"));

    public static final Target REGISTER_BUTTON =
            Target.the("botón para registrar usuario")
                    .located(By.name("register"));
}
