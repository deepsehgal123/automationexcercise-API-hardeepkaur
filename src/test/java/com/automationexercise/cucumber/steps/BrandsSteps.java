package com.automationexercise.cucumber.steps;

import com.automationexercise.productinfo.BrandDetailSteps;
import com.automationexercise.productinfo.ProductDetailSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import net.serenitybdd.annotations.Steps;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class BrandsSteps {

    @Steps
    BrandDetailSteps steps;
    @And("I verify getting all brand list")
    public void iVerifyGettingAllBrandList() {
        String data = steps.getAllBrandList();
        String jsonString = data.substring(data.indexOf("{"), data.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate products array exists and is not empty
        List<Object> brands = jsonPath.getList("brands");
        assertNotNull("Brands array should not be null", brands);
        assertTrue("Brands array should not be empty", !brands.isEmpty());

    }

    @When("I add new brand")
    public void iAddNewBrand() {

    }

    @Then("I verify response message {string} for brand")
    public void iVerifyResponseMessageForBrand(String arg0) {
        String response = steps.postBrand();
        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        List<Map<String, Object>> brandsBefore = jsonPath.getList("brands");
        System.out.println(brandsBefore);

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
