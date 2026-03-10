package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserAPI {

    static String BASE_URL = "https://jsonplaceholder.typicode.com";

    public static Response createUser(String title, String bodyText) {

        String body = "{\n" +
                "\"title\":\"" + title + "\",\n" +
                "\"body\":\"" + bodyText + "\",\n" +
                "\"userId\":1\n" +
                "}";

        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(BASE_URL + "/posts");
    }
}