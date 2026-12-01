package com.bonbonite.automation.stepdefinitions;

import com.bonbonite.automation.models.LoginCredentials;
import com.bonbonite.automation.questions.LoginResult;
import com.bonbonite.automation.tasks.Login;
import com.bonbonite.automation.tasks.OpenLoginPage;
import com.bonbonite.automation.utils.LoginTestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {


    @Given("The user is in the login Page")
    public void UserIsInTheLoginPage() throws Exception{
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenLoginPage.open()
        );
    }

    @When("the user put his id {string} and password {string}")
    public void theUserPutHisIdAndPassword(String identificationAlias, String passwordAlias) {


        LoginCredentials credentials = LoginTestData.resolve(
                identificationAlias,
                passwordAlias
        );

        OnStage.theActorInTheSpotlight()
                .attemptsTo(Login.withCredentials(credentials));
    }

    @Then("should see the auth result message {string}")
    public void shouldSeeHomePage(String expectedResult) {
        String actualResult = OnStage.theActorInTheSpotlight()
                .asksFor(LoginResult.value());

        assertThat(actualResult).isEqualTo(expectedResult);

    }


}
