package com.automationexercise.productinfo;

import com.automationexercise.constants.EndPoints;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.RestAssured.given;

public class ProductDetailSteps {

    @Step
    public String getAllProductList(){
      return SerenityRest.
                given()
                .when()
                .get(EndPoints.GET_ALL_PRODUCT)
                .then().log().all()
                .extract().asString();
    }

    @Step
    public String postProduct(){
       return given()
                .when()
                .post(EndPoints.GET_ALL_PRODUCT)
                .then().log().all()
                .extract().asString();
    }
}
