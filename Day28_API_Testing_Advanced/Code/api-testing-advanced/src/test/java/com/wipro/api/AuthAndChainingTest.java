package com.wipro.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Day 28 - Advanced API Testing
 * Covers: Authentication, Request Chaining, Request/Response Specs
 * Uses: reqres.in (free public API for testing)
 */
public class AuthAndChainingTest {

    private static String authToken;           // shared token between tests
    private static RequestSpecification  reqSpec;
    private static ResponseSpecification resSpec;

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ApiConfig.BASE_URI;

        // ── Request Specification ─────────────────────────────
        reqSpec = given()
            .contentType("application/json")
            .accept("application/json")
            .log().ifValidationFails();

        // ── Response Specification ────────────────────────────
        resSpec = RestAssured.expect()
            .contentType("application/json")
            .time(lessThan(5000L));
    }

    // Step 1: Login and capture the token
    @Test(priority = 1, description = "Login and extract Bearer token")
    public void testLogin() {
        String body = "{ "email": "" + ApiConfig.VALID_EMAIL + "", " +
                      "  "password": "" + ApiConfig.VALID_PASSWORD + "" }";

        Response response =
            given(reqSpec)
                .body(body)
            .when()
                .post(ApiConfig.LOGIN_PATH)
            .then()
                .spec(resSpec)
                .statusCode(200)
                .body("token", notNullValue())
            .extract().response();

        authToken = response.jsonPath().getString("token");
        System.out.println("Token extracted: " + authToken);
        Assert.assertNotNull(authToken, "Auth token must not be null");
    }

    // Step 2: Use token to make an authenticated GET request
    @Test(priority = 2, dependsOnMethods = "testLogin",
          description = "Use token to fetch user (request chaining)")
    public void testGetUserWithToken() {
        Assert.assertNotNull(authToken, "Token must be set from login test");

        Response response =
            given(reqSpec)
                .header("Authorization", "Bearer " + authToken)
                .pathParam("id", 2)
            .when()
                .get(ApiConfig.USERS_PATH + "/{id}")
            .then()
                .statusCode(200)
                .body("data.id",    equalTo(2))
                .body("data.email", notNullValue())
            .extract().response();

        String email = response.jsonPath().getString("data.email");
        System.out.println("Authenticated user email: " + email);
    }

    // Invalid login → verify 400 error
    @Test(description = "Verify error on invalid login credentials")
    public void testInvalidLogin() {
        String body = "{ "email": "" + ApiConfig.INVALID_EMAIL + "", " +
                      "  "password": "wrongpass" }";

        given(reqSpec)
            .body(body)
        .when()
            .post(ApiConfig.LOGIN_PATH)
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }

    // Parameterised GET using DataProvider-style loop
    @Test(description = "Validate multiple user IDs (parameterised)")
    public void testMultipleUsers() {
        int[] userIds = {1, 2, 3};
        for (int id : userIds) {
            given(reqSpec)
                .pathParam("id", id)
            .when()
                .get(ApiConfig.USERS_PATH + "/{id}")
            .then()
                .statusCode(200)
                .body("data.id", equalTo(id));
            System.out.println("Validated user id: " + id);
        }
    }

    // Schema-style field validation
    @Test(description = "Validate all required fields in user response")
    public void testUserResponseSchema() {
        given(reqSpec)
        .when()
            .get(ApiConfig.USERS_PATH + "/1")
        .then()
            .statusCode(200)
            .body("data",         notNullValue())
            .body("data.id",      instanceOf(Integer.class))
            .body("data.email",   matchesPattern(".*@.*\\..*"))
            .body("data.first_name", notNullValue())
            .body("data.last_name",  notNullValue())
            .body("data.avatar",  notNullValue());
    }
}
