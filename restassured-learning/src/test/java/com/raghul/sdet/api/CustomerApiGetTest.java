package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;
import io.restassured.http.ContentType;

public class CustomerApiGetTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8085;
    }

    @Test
    void getMissingCustomerReturns404() {
        given()
        .when()
            .get("/customers/99999")
        .then()
            .statusCode(404);
    }
    
    @Test
    void getExistingCustomerReturns200()
    {
    	given()
        .when()
            .get("/customers/4")
        .then()
            .statusCode(200)
            .body("name", equalTo("Meena"));
    }
    
    @Test
    void getCustomerChecksHeaderAndFields()
    {
    	given()
        .when()
            .get("/customers/4")
        .then().log().all()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(4))
            .body("name", equalTo("Meena"))
            .body("email", notNullValue())
            .body("email", containsString("@"));
    }
}