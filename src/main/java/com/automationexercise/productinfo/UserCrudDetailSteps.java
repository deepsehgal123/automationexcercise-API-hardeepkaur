package com.automationexercise.productinfo;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.model.UserRegisterPojo;
import io.cucumber.java.af.En;
import io.restassured.http.ContentType;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;

import static io.restassured.RestAssured.given;

public class UserCrudDetailSteps {

    @Step
    public String createUserData(String name, String email, String title, String birthdate, String birthmonth, String birthyear, String firstname, String lastname, String company, String address1, String address2, String country, String zipcode, String state, String city, String mobilenumber, String password) {
        UserRegisterPojo userRegisterPojo = new UserRegisterPojo();
        userRegisterPojo.setName(name);
        userRegisterPojo.setEmail(email);
        userRegisterPojo.setAddress1(address1);
        userRegisterPojo.setAddress2(address2);
        userRegisterPojo.setBirth_date(birthdate);
        userRegisterPojo.setBirth_month(birthmonth);
        userRegisterPojo.setTitle(title);
        userRegisterPojo.setBirth_year(birthyear);
        userRegisterPojo.setCompany(company);
        userRegisterPojo.setFirstname(firstname);
        userRegisterPojo.setLastname(lastname);
        userRegisterPojo.setMobile_number(mobilenumber);
        userRegisterPojo.setCity(city);
        userRegisterPojo.setCountry(country);
        userRegisterPojo.setState(state);
        userRegisterPojo.setZipcode(zipcode);
        userRegisterPojo.setPassword(password);
        return given()
                .contentType(ContentType.URLENC)
                .formParams("name", userRegisterPojo.getName(),
                        "email", userRegisterPojo.getEmail(),
                        "address1", userRegisterPojo.getAddress1(),
                        "address2", userRegisterPojo.getAddress2(),
                        "birth_day", userRegisterPojo.getBirth_date(),
                        "birth_month", userRegisterPojo.getBirth_month(),
                        "title", userRegisterPojo.getTitle(),
                        "birth_year", userRegisterPojo.getBirth_year(),
                        "company", userRegisterPojo.getCompany(),
                        "firstname", userRegisterPojo.getFirstname(),
                        "lastname", userRegisterPojo.getLastname(),
                        "mobile_number", userRegisterPojo.getMobile_number(),
                        "city", userRegisterPojo.getCity(),
                        "country", userRegisterPojo.getCountry(),
                        "state", userRegisterPojo.getState(),
                        "zipcode", userRegisterPojo.getZipcode(),
                        "password", userRegisterPojo.getPassword())
                .when()
                .post(EndPoints.CREATE_ACCOUNT).then().log().all().extract().asString();
    }

    @Step
    public String userDetailByEmailID(String email) {
        return given()
                .formParam("email", email)
                .when()
                .get(EndPoints.GET_USER_DETAIL_BY_EMAIL)
                .then().log().all().extract().asString();
    }

    @Step
    public String updateUserDetail(String name, String email, String title, String birthdate, String birthmonth, String birthyear, String firstname, String lastname, String company, String address1, String address2, String country, String zipcode, String state, String city, String mobilenumber, String password) {
        UserRegisterPojo userRegisterPojo = new UserRegisterPojo();
        userRegisterPojo.setName("updated" + name);
        userRegisterPojo.setEmail(email);
        userRegisterPojo.setAddress1(address1);
        userRegisterPojo.setAddress2(address2);
        userRegisterPojo.setBirth_date(birthdate);
        userRegisterPojo.setBirth_month(birthmonth);
        userRegisterPojo.setTitle(title);
        userRegisterPojo.setBirth_year(birthyear);
        userRegisterPojo.setCompany(company);
        userRegisterPojo.setFirstname(firstname);
        userRegisterPojo.setLastname(lastname);
        userRegisterPojo.setMobile_number(mobilenumber);
        userRegisterPojo.setCity(city);
        userRegisterPojo.setCountry(country);
        userRegisterPojo.setState(state);
        userRegisterPojo.setZipcode(zipcode);
        userRegisterPojo.setPassword(password);
        return given()
                .contentType(ContentType.URLENC)
                .formParams("name", userRegisterPojo.getName(),
                        "email", userRegisterPojo.getEmail(),
                        "address1", userRegisterPojo.getAddress1(),
                        "address2", userRegisterPojo.getAddress2(),
                        "birth_day", userRegisterPojo.getBirth_date(),
                        "birth_month", userRegisterPojo.getBirth_month(),
                        "title", userRegisterPojo.getTitle(),
                        "birth_year", userRegisterPojo.getBirth_year(),
                        "company", userRegisterPojo.getCompany(),
                        "firstname", userRegisterPojo.getFirstname(),
                        "lastname", userRegisterPojo.getLastname(),
                        "mobile_number", userRegisterPojo.getMobile_number(),
                        "city", userRegisterPojo.getCity(),
                        "country", userRegisterPojo.getCountry(),
                        "state", userRegisterPojo.getState(),
                        "zipcode", userRegisterPojo.getZipcode(),
                        "password", userRegisterPojo.getPassword())
                .when()
                .put(EndPoints.UPDATE_ACCOUNT).then().log().all().extract().asString();
    }

    @Step
    public String deleteUser(String email, String password) {
        return given().
                formParams("email", email, "password", password)
                .when()
                .delete(EndPoints.DELETE_ACCOUNT).then().extract().asString();
    }

}
