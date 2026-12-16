
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import p1.Logout;

public class LogoutTest {
    Logout obj = new Logout();
    @Test
    public void testValidLogout() {
        System.out.println("Testing Valid Logout");
        Assert.assertTrue(obj.logout(true));
        System.out.println("Valid Logout Successful");
        System.out.println();
    }
    @Test
    public void testInvalidLogout() {
        System.out.println("Testing Invalid Logout");
        Assert.assertFalse(obj.logout(false));
        System.out.println("Invalid Logout Test Passed");
        System.out.println();
    }
}
