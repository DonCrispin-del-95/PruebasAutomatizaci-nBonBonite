

package com.bonbonite.automation.stepdefinitions;

import com.bonbonite.automation.models.LoginCredentials;
import com.bonbonite.automation.questions.LoginResult;
import com.bonbonite.automation.tasks.Login;
import com.bonbonite.automation.tasks.OpenLoginPage;
import com.bonbonite.automation.utils.LoginTestData;
import com.bonbonite.automation.utils.TestResults;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    @Given("The user is in the login Page")
    public void userIsInTheLoginPage() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(OpenLoginPage.open());
    }

    @When("the user put his id {string} and password {string}")
    public void theUserPutHisIdAndPassword(
            String identificationAlias,
            String passwordAlias
    ) {
        LoginCredentials credentials = LoginTestData.resolve(
                identificationAlias,
                passwordAlias
        );

        OnStage.theActorInTheSpotlight()
                .attemptsTo(Login.withCredentials(credentials));
    }

    @Then("should see the auth result message {string}")
    public void shouldSeeAuthResult(String expectedResult) {

        assertThat(expectedResult)
                .isIn(
                        TestResults.ACCESS_SUCCESSFUL,
                        TestResults.INVALID_CREDENTIALS
                );

        String actualResult = OnStage.theActorInTheSpotlight()
                .asksFor(LoginResult.value());

        assertThat(actualResult)
                .isEqualTo(expectedResult);
    }
}
