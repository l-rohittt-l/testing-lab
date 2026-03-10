package tests;

import api.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductUpdateTest {

    @Test
    public void testUpdateProduct() {

        int productId = 3;

        Response res = ProductAPI.updateProduct(productId, "Updated Phone", 77777);

        System.out.println(res.asPrettyString());

        // STATUS VALIDATION
        Assert.assertEquals(res.statusCode(), 200);

        // FIELD VALIDATION
        String title = res.jsonPath().getString("title");
        int price = res.jsonPath().getInt("price");
        int id = res.jsonPath().getInt("id");

        Assert.assertEquals(id, productId);
        Assert.assertEquals(title, "Updated Phone");
        Assert.assertEquals(price, 77777);
    }
}