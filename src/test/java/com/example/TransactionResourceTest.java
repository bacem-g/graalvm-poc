package com.example;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class TransactionResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
          .when().get("/transactions")
          .then()
             .statusCode(200);
    }

}