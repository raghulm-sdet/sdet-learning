package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CustomerApiValidationTest extends BaseApiTest {

    @Test
    void putWithoutEmailReturns400() {
        createdId = createCustomer("Temp User", uniqueEmail("temp"));

        given()
            .contentType(ContentType.JSON)
            .body("{\"name\": \"Only Name\"}")
        .when()
            .put("/customers/" + createdId)
        .then()
            .statusCode(400);
    }

    @Test
    void postWithoutEmailReturns400() {
        Response response =
        given()
            .contentType(ContentType.JSON)
            .body("{\"name\": \"No Email\"}")
        .when()
            .post("/customers");

        // if the API wrongly created the row, remember its id so cleanup removes it
        if (response.statusCode() == 201) {
            createdId = response.path("id");
        }

        assertEquals(400, response.statusCode());
    }
}