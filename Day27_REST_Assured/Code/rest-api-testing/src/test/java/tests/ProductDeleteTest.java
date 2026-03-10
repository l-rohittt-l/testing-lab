package tests;

import api.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDeleteTest {

    @Test
    public void testDeleteProduct() {

        int productId = 3;

        Response res = ProductAPI.deleteProduct(productId);

        System.out.println(res.asPrettyString());

        // STATUS CODE VALIDATION
        Assert.assertEquals(res.statusCode(), 200);

        // RESPONSE VALIDATION
        int id = res.jsonPath().getInt("id");
        boolean isDeleted = res.jsonPath().getBoolean("isDeleted");

        Assert.assertEquals(id, productId);
        Assert.assertTrue(isDeleted);
    }
}