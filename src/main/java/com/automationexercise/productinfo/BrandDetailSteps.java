package com.automationexercise.productinfo;

import com.automationexercise.constants.EndPoints;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.RestAssured.given;

public class BrandDetailSteps {

    @Step
    public String getAllBrandList(){
      return SerenityRest.
                given()
                .when()
                .get(EndPoints.GET_ALL_BRAND)
                .then().log().all()
                .extract().asString();
    }

    @Step
    public String postBrand(){
       return given()
                .when()
                .post(EndPoints.GET_ALL_BRAND)
                .then().log().all()
                .extract().asString();
    }
}
