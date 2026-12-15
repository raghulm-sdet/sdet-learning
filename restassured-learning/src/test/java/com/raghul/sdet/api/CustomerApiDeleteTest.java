package com.raghul.sdet.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.emptyString;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CustomerApiDeleteTest extends BaseApiTest {

    @BeforeEach
    void createTestCustomer() {
        createdId = createCustomer("Temp User", uniqueEmail("temp"));
    }

    @Test
    void deleteCustomerReturns204AndRemovesRow() throws SQLException {
        given()
        .when()
            .delete("/customers/" + createdId)
        .then()
            .statusCode(204)
            .body(emptyString());

        given()
        .when()
            .get("/customers/" + createdId)
        .then()
            .statusCode(404);

        assertNull(DbHelper.findEmailById(createdId));
    }

    @Test
    void deleteMissingCustomerReturns404() {
        given()
        .when()
            .delete("/customers/99999")
        .then()
            .statusCode(404);
    }
}