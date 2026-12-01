
package com.bonbonite.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginPage {

    private LoginPage() {
    }

    public static final Target IDENTIFICATION_NUMBER =
            Target.the("campo de número de cédula")
                    .located(By.id("username"));

    public static final Target PASSWORD =
            Target.the("campo de contraseña")
                    .located(By.id("password"));

    public static final Target LOGIN_BUTTON =
            Target.the("botón de iniciar sesión")
                    .located(By.name("login"));

    public static final Target INVALID_CREDENTIALS_MESSAGE =
            Target.the("mensaje de credenciales inválidas")
                    .located(By.xpath(
                            "//li[contains(., 'Nombre de usuario o contraseña inválidos')]"
                    ));
}
