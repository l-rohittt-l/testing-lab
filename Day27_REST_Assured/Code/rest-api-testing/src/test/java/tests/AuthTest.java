package tests;

import api.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest {

// Method 1 to Login This Method below -> ProductAPI.loginUser(String username, String password) -> ProductAPI.getProfile(String token)
	
//    @Test
//    public void testLoginAndGetProfile() {
//
//        // -------- LOGIN --------
//    	  Response loginRes = ProductAPI.loginUser("emilys", "emilyspass");
//
//        System.out.println(loginRes.asPrettyString());
//
//        Assert.assertEquals(loginRes.statusCode(), 200);
//
//        String token = loginRes.jsonPath().getString("accessToken");
//
//        Assert.assertNotNull(token);
//
//        System.out.println("TOKEN = " + token);
//
//        // -------- CALL SECURED API --------
//        Response profileRes = ProductAPI.getProfile(token);
//
//        System.out.println(profileRes.asPrettyString());
//
//        Assert.assertEquals(profileRes.statusCode(), 200);
//
//        String username = profileRes.jsonPath().getString("username");
//
//        Assert.assertEquals(username, "emilys");
//    }
	
//	 Method 2 -> AuthTest.testProfile() -> ProductAPI.getProfile() -> utils.TokenManager.getToken()
	@Test
	public void testProfile() {

	    Response res = ProductAPI.getProfile();

	    System.out.println(res.asPrettyString());

	    Assert.assertEquals(res.statusCode(), 200);

	    String username = res.jsonPath().getString("username");

	    Assert.assertEquals(username, "emilys");
	}
}