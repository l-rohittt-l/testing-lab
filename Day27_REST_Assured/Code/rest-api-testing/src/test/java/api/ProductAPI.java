package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductAPI {

    static String BASE_URL = "https://dummyjson.com";

    // GET ALL PRODUCTS (USING)
    public static Response getAllProducts() {

        return RestAssured
                .given()
                .when()
                .get(BASE_URL + "/products?limit=194");
    }

    // GET SINGLE PRODUCT (USING GET)
    public static Response getSingleProduct(int id) {

        return RestAssured
                .given()
                .when()
                .get(BASE_URL + "/products/" + id);
    }
    
    // CREATE PRODUCT (USING POST)
    public static Response createProduct(String title, int price) {

        String body = "{\n" +
                "\"title\":\"" + title + "\",\n" +
                "\"price\":" + price + "\n" +
                "}";

        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(BASE_URL + "/products/add");
    }
    
    // UPDATE PRODUCT (PUT)
    public static Response updateProduct(int id, String newTitle, int newPrice) {

        String body = "{\n" +
                "\"title\":\"" + newTitle + "\",\n" +
                "\"price\":" + newPrice + "\n" +
                "}";

        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put(BASE_URL + "/products/" + id);
    }
    
    // DELETE PRODUCT
    public static Response deleteProduct(int id) {

        return RestAssured
                .given()
                .when()
                .delete(BASE_URL + "/products/" + id);
    }
    
    //AUTH
    // LOGIN API → RETURNS TOKEN
    public static Response loginUser(String username, String password) {

        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(new java.util.HashMap<String, String>() {{
                    put("username", username);
                    put("password", password);
                }})
                .when()
                .post("https://dummyjson.com/auth/login");
    }
    // GET USER PROFILE USING TOKEN -- METHOD 1 
    public static Response getProfile(String token) {

        return RestAssured
                .given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("https://dummyjson.com/auth/me");
    }
    
    // GET USER PROFILE USING TOKEN -- METHOD 1 
    public static Response getProfile() {

        String token = utils.TokenManager.getToken();

        return RestAssured
                .given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("https://dummyjson.com/auth/me");
    }
}