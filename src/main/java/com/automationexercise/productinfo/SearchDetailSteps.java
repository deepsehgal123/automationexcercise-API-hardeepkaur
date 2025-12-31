package com.automationexercise.productinfo;

import com.automationexercise.constants.EndPoints;
import net.serenitybdd.annotations.Step;

import static io.restassured.RestAssured.given;

public class SearchDetailSteps {

    @Step
    public String searchProduct() {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", "tshirt")
                .when()
                .post(EndPoints.SEARCH_PRODUCT)
                .then().log().all()
                .extract().asString();
    }


    @Step
    public String searchProductWithoutParams() {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post(EndPoints.SEARCH_PRODUCT)
                .then().log().all()
                .extract().asString();
    }

}
