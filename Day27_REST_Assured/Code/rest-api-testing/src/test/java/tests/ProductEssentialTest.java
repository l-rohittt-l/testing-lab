package tests;

import api.ProductAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductEssentialTest {

    // ---------- GET SINGLE PRODUCT (ESSENTIAL FIELDS ONLY) ----------
    @Test
    public void testSingleProductEssentialFields() {

        Response res = ProductAPI.getSingleProduct(3);

        Assert.assertEquals(res.statusCode(), 200);

        int id = res.jsonPath().getInt("id");
        String title = res.jsonPath().getString("title");
        double price = res.jsonPath().getDouble("price");
        String brand = res.jsonPath().getString("brand");

        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("Brand: " + brand);

        Assert.assertEquals(id, 3);
        Assert.assertNotNull(title);
        Assert.assertTrue(price > 0);
        Assert.assertNotNull(brand);
    }


    // ---------- GET ALL PRODUCTS (ESSENTIAL LIST ONLY) ----------
    @Test
    public void testAllProductsEssentialFields() {

        Response res = ProductAPI.getAllProducts();

        Assert.assertEquals(res.statusCode(), 200);

        List<String> titles = res.jsonPath().getList("products.title");
        List<Integer> ids = res.jsonPath().getList("products.id");

        System.out.println("Product Count = " + titles.size());
        System.out.println("First Product = " + titles.get(0));

        Assert.assertTrue(titles.size() > 0);
        Assert.assertTrue(ids.contains(1));
    }
}