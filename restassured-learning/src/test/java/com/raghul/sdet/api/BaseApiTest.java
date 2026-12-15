package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;

import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public abstract class BaseApiTest {

    protected Integer createdId;

    @BeforeAll
    static void setup() {
    	assertNotNull(System.getenv("SDET_DB_PASSWORD"), "Set SDET_DB_PASSWORD in the run configuration");
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8085;
    }

    protected static String uniqueEmail(String prefix) {
        return prefix + System.currentTimeMillis() + "@test.com";
    }

    protected Integer createCustomer(String name, String email) {
        String body = "{\"name\": \"" + name + "\", \"email\": \"" + email + "\"}";

        return given()
            .contentType(ContentType.JSON)
            .body(body)
        .when()
            .post("/customers")
        .then()
            .statusCode(201)
            .extract().path("id");
    }

    @AfterEach
    void cleanUp() throws SQLException {
        if (createdId != null) {
            DbHelper.deleteById(createdId);
            createdId = null;
        }
    }
}