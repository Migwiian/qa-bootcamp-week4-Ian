package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    static String firstProductId;
    private static final String BASE_URL = "https://api.practicesoftwaretesting.com";

    @BeforeAll
    static void setUp() {
        // Fetch the first product ID once before any tests run
        firstProductId = given()
                .baseUri(BASE_URL)
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .extract()
                .path("data[0].id");

        System.out.println("Fetched first product ID: " + firstProductId);
    }

    @AfterAll
    static void tearDown() {
        System.out.println("Legacy tests completed.");
    }

    @Test
    void test1() {
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/products")
                .then()
                .statusCode(200);
    }

    // test2 removed because its logic moved to @BeforeAll setUp()

    @Test
    void test3() {
        // Now safe to use firstProductId because @BeforeAll ran first
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/products/" + firstProductId)
                .then()
                .statusCode(200)
                .body("id", equalTo(firstProductId));
    }

    @Test
    void productCount() {
        // Removed Thread.sleep(3000).
        // Note: The value 12 is hardcoded. If the API data changes, this test will fail.
        // A better approach is to check total > 0, but we keep the original intent here.
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .body("total", equalTo(12));
    }

    @Test
    void brandsWork() {
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/brands")
                .then()
                .body(notNullValue());
    }

    @Test
    void categories() {
        // Fixed: Now only passes if status is 200.
        // Previously it passed on 404 or 500, which meant it didn't actually test anything.
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/categories")
                .then()
                .statusCode(200);
    }
}
