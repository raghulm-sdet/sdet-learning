package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;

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
}