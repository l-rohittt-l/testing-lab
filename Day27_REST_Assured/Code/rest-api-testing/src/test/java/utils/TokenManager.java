package utils;

import api.ProductAPI;
import io.restassured.response.Response;

public class TokenManager {

    private static String token;

    public static String getToken() {

        if (token == null) {

            Response res = ProductAPI.loginUser("emilys", "emilyspass");

            token = res.jsonPath().getString("accessToken");

            System.out.println("Generated Token: " + token);
        }

        return token;
    }
}