package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import io.restassured.http.ContentType;

public class CustomerApiCrudFlowTest extends BaseApiTest {

    @Test
    void fullCrudLifecycle() throws SQLException {
        // 1. CREATE (createdId is set at once, so cleanup works even if a later step fails)
        String email = uniqueEmail("flow");
        createdId = createCustomer("Flow User", email);

        // 2. READ: what we created comes back
        given()
        .when()
            .get("/customers/" + createdId)
        .then()
            .statusCode(200)
            .body("name", equalTo("Flow User"))
            .body("email", equalTo(email));

        // 3. UPDATE
        String newEmail = uniqueEmail("flowupdated");
        given()
            .contentType(ContentType.JSON)
            .body("{\"name\": \"Flow Updated\", \"email\": \"" + newEmail + "\"}")
        .when()
            .put("/customers/" + createdId)
        .then()
            .statusCode(200);

        // 4. READ again: the change is really stored
        given()
        .when()
            .get("/customers/" + createdId)
        .then()
            .statusCode(200)
            .body("name", equalTo("Flow Updated"))
            .body("email", equalTo(newEmail));

        // 5. DELETE
        given()
        .when()
            .delete("/customers/" + createdId)
        .then()
            .statusCode(204);

        // 6. READ again: gone from the API and from the database
        given()
        .when()
            .get("/customers/" + createdId)
        .then()
            .statusCode(404);

        assertNull(DbHelper.findEmailById(createdId));
    }
}