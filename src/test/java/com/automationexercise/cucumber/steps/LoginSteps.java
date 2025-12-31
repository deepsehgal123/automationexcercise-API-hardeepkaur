package com.automationexercise.cucumber.steps;

import com.automationexercise.productinfo.UserLoginSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Steps;

import static org.junit.Assert.assertEquals;


public class LoginSteps {

    @Steps
    UserLoginSteps steps;
    protected String jsonString;
    protected JsonPath jsonPath;

    @When("I login with valid credential")
    public void iLoginWithValidCredential() {
        String response = steps.userLogin();
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));
    }

    @And("I verify {string} message")
    public void iVerifyMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }

    @When("I login with only password")
    public void iLoginWithOnlyPassword() {
        String response = steps.userLoginWithoutEmail();
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(400, jsonPath.getInt("responseCode"));

    }

    @And("I verify {string} error message")
    public void iVerifyErrorMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }

    @When("I send DELETE request to the verifyLogin API")
    public void iSendDELETERequestToTheVerifyLoginAPI() {
        String response = steps.userDeleteRequest();
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(405, jsonPath.getInt("responseCode"));
    }

    @Then("I verify the error message {string}")
    public void iVerifyTheErrorMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }

    @When("I login with invalid credential")
    public void iLoginWithInvalidCredential() {
        String response = steps.invalidUserLogin();
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(404, jsonPath.getInt("responseCode"));
    }

    @Then("I get error message {string}")
    public void iGetErrorMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }
}
