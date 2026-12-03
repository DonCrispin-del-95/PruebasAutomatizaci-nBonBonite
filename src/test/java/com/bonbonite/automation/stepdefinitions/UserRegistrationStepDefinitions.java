package com.bonbonite.automation.stepdefinitions;


import com.bonbonite.automation.models.RegisterInformation;
import com.bonbonite.automation.questions.RegistrationResult;
import com.bonbonite.automation.tasks.OpenLoginPage;
import com.bonbonite.automation.tasks.OpenRegistrationForm;
import com.bonbonite.automation.tasks.RegistrationForm;
import com.bonbonite.automation.utils.RegisterTestData;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class UserRegistrationStepDefinitions {
    @Given("The user is in account page")
    public void UserIsInAccountPage(){
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenLoginPage.open(),
                OpenRegistrationForm.open()
        );


    }

    @When("completes the form whit the data")
    public void theUserCompleteRegistrationForm(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();

        assertThat(rows).hasSize(1);

        RegisterInformation information =
                RegisterTestData.resolve(rows.get(0));

        OnStage.theActorInTheSpotlight()
                .attemptsTo(RegistrationForm.withInformation(information));
    }

    @Then("should see register succesful message")
    public void shouldSeeRegisterSuccessfulMessage() {

        Boolean registrationSuccessful =
                OnStage.theActorInTheSpotlight()
                        .asksFor(RegistrationResult.isSuccessful());

        assertThat(registrationSuccessful)
                .isTrue();
    }
}
