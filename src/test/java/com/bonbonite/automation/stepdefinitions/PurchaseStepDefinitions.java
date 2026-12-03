package com.bonbonite.automation.stepdefinitions;


import com.bonbonite.automation.questions.LoginResult;
import com.bonbonite.automation.tasks.Login;
import com.bonbonite.automation.tasks.OpenLoginPage;
import com.bonbonite.automation.utils.PurchaseAuthentication;
import com.bonbonite.automation.utils.TestResults;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;


public class PurchaseStepDefinitions {
    @Given("the user is logged in")
    public void theUserIsLoggedIn() {

        OnStage.theActorInTheSpotlight()
                .attemptsTo(OpenLoginPage.open());

        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Login.withCredentials(
                                PurchaseAuthentication.credentials()
                        )
                );
    }



    @When("the user searches for a product")
    public void theUserSearchForProduct() {

    }
    @And("adds the selected product to the cart")
    public void addSelectedProductToCart(){}
    @And("completes the checkout information")
    public void completesCheckoutInformation(){}

    @Then("the purchase should be confirmed")
    public void PurchaseShouldBeConfirmed() {


    }

}
