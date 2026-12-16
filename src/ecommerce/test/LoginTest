
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import p1.login;

public class LoginTest {
    login obj = new login();
    @Test
    public void testValidLogin() {
        System.out.println("Testing Valid Login");
        Assert.assertTrue(obj.Login("admin", "12345"));
        System.out.println("Valid Login Successful");
        System.out.println();
    }
    @Test
    public void testInvalidLogin() {
        System.out.println("Testing Invalid Login");
        Assert.assertFalse(obj.Login("admin", "wrong"));
        System.out.println("Invalid Login Test Passed");
        System.out.println();
    }
    @Test
    public void testEmptyLogin() {
        System.out.println("Testing Empty Login");
        Assert.assertFalse(obj.Login("", ""));
        System.out.println("Empty Login Test Passed");
        System.out.println();
    }
}
