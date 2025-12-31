package com.automationexercise.cucumber.steps;

import com.automationexercise.productinfo.ProductDetailSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Steps;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;


public class ProductSteps {
    @Steps
    ProductDetailSteps steps;

    @Given("Automationexercise application is running")
    public void automationexerciseApplicationIsRunning() {

    }

    @When("I create get method")
    public void iCreateGetMethod() {

    }

    @And("I verify getting all product list")
    public void iVerifyGettingAllProductList() {
        String data = steps.getAllProductList();
        String jsonString = data.substring(data.indexOf("{"), data.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate products array exists and is not empty
        List<Object> products = jsonPath.getList("products");
        assertNotNull("Products array should not be null", products);
        assertTrue("Products array should not be empty", !products.isEmpty());
    }

    @When("I add new product")
    public void iAddNewProduct() {

    }

    @Then("I verify response message {string}")
    public void iVerifyResponseMessage(String arg0) {
        String response = steps.postProduct();
        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        List<Map<String, Object>> productsBefore = jsonPath.getList("products");
        System.out.println(productsBefore);

        //Status code should be 405 (Method Not Allowed)
        assertEquals(405, jsonPath.getInt("responseCode"));

        //Response body should contain responseCode
        assertNotNull("responseCode is missing", jsonPath.get("responseCode"));

        //Response body should contain message
        assertNotNull("message is missing", jsonPath.get("message"));

        //The message should clearly state that POST method is not supported
        assertEquals("This request method is not supported.", jsonPath.get("message"));
    }

}
