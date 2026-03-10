package tests;

import api.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest {

    @Test
    public void testGetAllProducts() {

        Response res = ProductAPI.getAllProducts();

        System.out.println(res.asPrettyString());

        Assert.assertEquals(res.statusCode(), 200);

        int count = res.jsonPath().getList("products").size();

        Assert.assertTrue(count > 0);
    }

//    @Test
//    public void testGetSingleProduct() {
//
//        Response res = ProductAPI.getSingleProduct(3);
//
//        System.out.println(res.asPrettyString());
//
//        Assert.assertEquals(res.statusCode(), 200);
//
//        int id = res.jsonPath().getInt("id");
//
//        Assert.assertEquals(id, 3);
//    }
    
//    @Test
//    public void testCreateProduct() {
//
//        Response res = ProductAPI.createProduct("Iphone", 99999);
//
//        System.out.println(res.asPrettyString());
//
//        Assert.assertEquals(res.statusCode(), 201);
//
//        String title = res.jsonPath().getString("title");
//        int price = res.jsonPath().getInt("price");
//
//        Assert.assertEquals(title, "Iphone");
//        Assert.assertEquals(price, 99999);
//    }
}