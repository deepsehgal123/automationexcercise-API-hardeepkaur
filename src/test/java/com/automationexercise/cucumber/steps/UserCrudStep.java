package com.automationexercise.cucumber.steps;

import com.automationexercise.productinfo.UserCrudDetailSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Steps;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class UserCrudStep {
    @Steps
    UserCrudDetailSteps steps;
    protected String jsonString;
    protected JsonPath jsonPath;

    @When("I enter user detail name {string} email {string} title {string}  birthdate {string} birthmonth {string} birthyear {string} firstname {string} lastname {string} company {string} address {string} address {string} country {string} zipcode {string} state {string} city {string} mobilenumber {string} password {string}")
    public void iEnterUserDetailNameEmailTitleBirthdateBirthmonthBirthyearFirstnameLastnameCompanyAddressAddressCountryZipcodeStateCityMobilenumber(String name, String email, String title, String birthdate, String birthmonth, String birthyear, String firstname, String lastname, String company, String address1, String address2, String country, String zipcode, String state, String city, String mobilenumber, String password) {
        String response = steps.createUserData(name, email, title, birthdate, birthmonth, birthyear, firstname, lastname, company, address1, address2, country, zipcode, state, city, mobilenumber, password);

        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(201, jsonPath.getInt("responseCode"));
    }

    @Then("I verify the successfully message {string}")
    public void iVerifyTheSuccessfullyMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }

    @When("I enter user email id {string}")
    public void iEnterUserEmailId(String email) {
        String response = steps.userDetailByEmailID(email);
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        assertEquals(200, jsonPath.getInt("responseCode"));
    }

    @Then("I verify user detail")
    public void iVerifyUserDetail() {
        Map<String, Object> user = jsonPath.getMap("user");
        assertNotNull("User array should not be null", user);
        assertFalse("User map is empty", user.isEmpty());
    }

    @When("I update user detail name {string} email {string} title {string}  birthdate {string} birthmonth {string} birthyear {string} firstname {string} lastname {string} company {string} address {string} address {string} country {string} zipcode {string} state {string} city {string} mobilenumber {string} password {string}")
    public void iUpdateUserDetailNameEmailTitleBirthdateBirthmonthBirthyearFirstnameLastnameCompanyAddressAddressCountryZipcodeStateCityMobilenumberPassword(String name, String email, String title, String birthdate, String birthmonth, String birthyear, String firstname, String lastname, String company, String address1, String address2, String country, String zipcode, String state, String city, String mobilenumber, String password) {
        String response = steps.updateUserDetail(name, email, title, birthdate, birthmonth, birthyear, firstname, lastname, company, address1, address2, country, zipcode, state, city, mobilenumber, password);
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        assertEquals(200, jsonPath.getInt("responseCode"));

    }

    @Then("I verify the update successfully message {string}")
    public void iVerifyTheUpdateSuccessfullyMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }

    @When("I enter user email id {string} and password {string}")
    public void iEnterUserEmailIdAndPassword(String email, String password) {
        String response = steps.deleteUser(email, password);
        jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        jsonPath = new JsonPath(jsonString);

        assertEquals(200, jsonPath.getInt("responseCode"));
    }

    @Then("I verify user delete account message {string}")
    public void iVerifyUserDeleteAccountMessage(String message) {
        assertEquals(message, jsonPath.get("message"));
    }
}
