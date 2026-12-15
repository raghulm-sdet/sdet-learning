package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.restassured.http.ContentType;

public class CustomerApiPutTest extends BaseApiTest {

    @BeforeEach
    void createTestCustomer() {
        createdId = createCustomer("Temp User", uniqueEmail("temp"));
    }

    @Test
    void updateCustomerReturns200AndNewValues() throws SQLException {
        String newEmail = uniqueEmail("updated");
        String body = "{\"name\": \"Temp Updated\", \"email\": \"" + newEmail + "\"}";

        given()
            .contentType(ContentType.JSON)
            .body(body)
        .when()
            .put("/customers/" + createdId)
        .then()
            .statusCode(200)
            .body("id", equalTo(createdId))
            .body("name", equalTo("Temp Updated"))
            .body("email", equalTo(newEmail));

        // DB check: the update really reached the database
        assertEquals(newEmail, DbHelper.findEmailById(createdId));
    }

    @Test
    void updateMissingCustomerReturns404() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"name\": \"Nobody\", \"email\": \"nobody@test.com\"}")
        .when()
            .put("/customers/99999")
        .then()
            .statusCode(404);
    }
}