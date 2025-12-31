package com.automationexercise.cucumber.steps;

import com.automationexercise.productinfo.SearchDetailSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Steps;

import java.util.List;

import static org.junit.Assert.*;

public class SearchSteps {
    @Steps
    SearchDetailSteps steps;

    @When("I search product")
    public void iSearchProduct() {

    }

    @And("I verify get detail of search product")
    public void iVerifyGetDetailOfSearchProduct() {
        String response = steps.searchProduct();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate products array exists and is not empty
        List<Object> products = jsonPath.getList("products");
        assertNotNull("Products array should not be null", products);
        assertTrue("Products array should not be empty", !products.isEmpty());
    }

    @When("I search product without any product parameter")
    public void iSearchProductWithoutAnyProductParameter() {

    }

    @Then("I verify error message")
    public void iVerifyErrorMessage() {
        String response = steps.searchProductWithoutParams();
        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(400, jsonPath.getInt("responseCode"));

        assertEquals("Bad request, search_product parameter is missing in POST request.", jsonPath.get("message"));
    }
}
