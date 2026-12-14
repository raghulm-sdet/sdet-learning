package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerApiPostTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8085;
    }
    
    private Integer createdId;
    
    @Test
    void createCustomerReturns201AndSavesRow() throws SQLException {
        String email = "ravi" + System.currentTimeMillis() + "@test.com";
        String body = "{\"name\": \"Ravi\", \"email\": \"" + email + "\"}";

        createdId =
        given()
            .contentType(ContentType.JSON)
            .body(body)
        .when()
            .post("/customers")
        .then()
            .statusCode(201)
            .body("name", equalTo("Ravi"))
            .extract().path("id");

        // DB check: the row really exists
        assertEquals(email, DbHelper.findEmailById(createdId));
    }
    
    @AfterEach
    void cleanUp() throws SQLException {
        if (createdId != null) {
            DbHelper.deleteById(createdId);
            createdId = null;
        }
    }
}