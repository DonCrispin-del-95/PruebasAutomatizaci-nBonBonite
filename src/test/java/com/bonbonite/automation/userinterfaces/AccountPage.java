
package com.bonbonite.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class AccountPage {

    private AccountPage() {
    }

    public static final Target WELCOME_MESSAGE =
            Target.the("mensaje de bienvenida de la cuenta")
                    .located(By.xpath(
                            "//p[@class='mt-4 text-lg my-account-dashboard']"
                    ));
}
