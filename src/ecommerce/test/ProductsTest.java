
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import p1.Products;

public class ProductsTest {
    Products obj = new Products();
    @Test
    public void testViewProducts() {
        System.out.println("Testing View Products");
        Assert.assertTrue(obj.viewProducts());
        System.out.println("View Products Successful");
        System.out.println();
    }
    @Test
    public void testAddToCart() {
        System.out.println("Testing Add To Cart");
        Assert.assertTrue(obj.addToCart(2));
        System.out.println("Product Added To Cart Successfully");
        System.out.println();
    }
    @Test
    public void testRemoveFromCart() {
        System.out.println("Testing Remove From Cart");
        Assert.assertTrue(obj.removeFromCart(2));
        System.out.println("Product Removed From Cart Successfully");
        System.out.println();
    }
    @Test
    public void testInvalidQuantity() {
        System.out.println("Testing Invalid Quantity");
        Assert.assertFalse(obj.addToCart(0));
        System.out.println("Invalid Quantity Test Passed");
        System.out.println();
    }
}
