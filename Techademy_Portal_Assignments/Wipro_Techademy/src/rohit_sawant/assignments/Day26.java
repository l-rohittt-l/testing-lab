package rohit_sawant.assignments;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Day26 {

    public static void main(String[] args) {

        try {

            // Base URL
            RestAssured.baseURI = "https://example.com";

            // ===============================
            // Step 1: Register User (POST)
            // ===============================

            String registerBody = "{\n" +
                    "  \"name\": \"Rohit\",\n" +
                    "  \"email\": \"rohit" + System.currentTimeMillis() + "@mail.com\",\n" +
                    "  \"password\": \"Password123\"\n" +
                    "}";

            Response registerResponse =
                    given()
                            .header("Content-Type", "application/json")
                            .body(registerBody)
                    .when()
                            .post("/api/register")
                    .then()
                            .assertThat()
                            .statusCode(201)  // Validate status code
                            .time(lessThan(3000L)) // Validate response time < 3 seconds
                            .body("accessToken", notNullValue())
                            .body("userId", notNullValue())
                            .extract()
                            .response();

            // ===============================
            // Step 2: Extract accessToken using Jackson
            // ===============================

            String responseString = registerResponse.asString();

            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readTree(responseString);

            String accessToken = jsonNode.get("accessToken").asText();
            String userId = jsonNode.get("userId").asText();

            System.out.println("User Registered Successfully!");
            System.out.println("User ID: " + userId);
            System.out.println("Access Token: " + accessToken);

            // ===============================
            // Step 3: Get User Profile (GET)
            // ===============================

            Response profileResponse =
                    given()
                            .header("Authorization", "Bearer " + accessToken)
                    .when()
                            .get("/api/profile")
                    .then()
                            .assertThat()
                            .statusCode(200)
                            .body("name", notNullValue())
                            .body("email", notNullValue())
                            .body("userId", notNullValue())
                            .extract()
                            .response();

            System.out.println("Profile fetched successfully!");

            // ===============================
            // Step 4: Update User Profile (PUT)
            // ===============================

            String updateBody = "{\n" +
                    "  \"name\": \"Updated Rohit\"\n" +
                    "}";

            Response updateResponse =
                    given()
                            .header("Authorization", "Bearer " + accessToken)
                            .header("Content-Type", "application/json")
                            .body(updateBody)
                    .when()
                            .put("/api/profile")
                    .then()
                            .assertThat()
                            .statusCode(200)
                            .body("name", equalTo("Updated Rohit"))
                            .extract()
                            .response();

            System.out.println("Profile updated successfully!");

            // ===============================
            // Final Success Message
            // ===============================

            System.out.println("\n✅ ALL API TESTS PASSED SUCCESSFULLY!");

        } catch (Exception e) {
            System.out.println("❌ Test Failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}