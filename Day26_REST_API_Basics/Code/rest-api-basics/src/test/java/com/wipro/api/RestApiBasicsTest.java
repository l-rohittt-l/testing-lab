package com.wipro.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Day 26 - REST API Testing with REST Assured
 * Uses JSONPlaceholder (free public test API): https://jsonplaceholder.typicode.com
 */
public class RestApiBasicsTest {

    @BeforeClass
    public void setUp() {
        // Set base URI once for all tests in this class
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // ── GET ───────────────────────────────────────────────────

    @Test(description = "GET all posts and verify status code")
    public void testGetAllPosts() {
        given()
            .log().uri()           // log the request URI
        .when()
            .get("/posts")
        .then()
            .log().status()        // log the response status
            .statusCode(200)
            .body("size()", equalTo(100))       // 100 posts returned
            .body("[0].userId", notNullValue());
    }

    @Test(description = "GET a single post by ID")
    public void testGetPostById() {
        Response response =
            given()
                .pathParam("id", 1)
            .when()
                .get("/posts/{id}")
            .then()
                .statusCode(200)
                .body("id",     equalTo(1))
                .body("title",  notNullValue())
                .body("userId", equalTo(1))
            .extract().response();

        // Extract and print a field
        String title = response.jsonPath().getString("title");
        System.out.println("Post title: " + title);
        Assert.assertNotNull(title);
    }

    @Test(description = "GET posts with query parameter")
    public void testGetPostsByUserId() {
        given()
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(10))           // user 1 has 10 posts
            .body("userId", everyItem(equalTo(1)));
    }

    // ── POST ──────────────────────────────────────────────────

    @Test(description = "POST – Create a new post")
    public void testCreatePost() {
        String requestBody = "{ "title": "Test Post", "body": "Created by REST Assured", "userId": 1 }";

        Response response =
            given()
                .contentType("application/json")
                .body(requestBody)
            .when()
                .post("/posts")
            .then()
                .statusCode(201)   // 201 Created
                .body("id",    notNullValue())
                .body("title", equalTo("Test Post"))
            .extract().response();

        int newId = response.jsonPath().getInt("id");
        System.out.println("Created post with id: " + newId);
        Assert.assertTrue(newId > 0);
    }

    // ── PUT ───────────────────────────────────────────────────

    @Test(description = "PUT – Update a post")
    public void testUpdatePost() {
        String updatedBody = "{ "id": 1, "title": "Updated Title", "body": "Updated body", "userId": 1 }";

        given()
            .contentType("application/json")
            .pathParam("id", 1)
            .body(updatedBody)
        .when()
            .put("/posts/{id}")
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Title"));
    }

    // ── DELETE ────────────────────────────────────────────────

    @Test(description = "DELETE – Delete a post")
    public void testDeletePost() {
        given()
            .pathParam("id", 1)
        .when()
            .delete("/posts/{id}")
        .then()
            .statusCode(200);   // JSONPlaceholder returns 200 for DELETE

        System.out.println("Post deleted successfully.");
    }

    // ── Validate Response Time ────────────────────────────────

    @Test(description = "Verify response time is acceptable")
    public void testResponseTime() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .time(lessThan(3000L));  // response must be under 3 seconds
    }
}
