
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import p1.Registration;

public class RegistrationTest {
    Registration obj = new Registration();
    @Test
    public void testValidRegistration() {
        System.out.println("Testing Valid Registration");
        Assert.assertTrue(
            obj.register("Yash", "yash@gmail.com", "12345"));
        System.out.println("Valid Registration Successful");
        System.out.println();
    }
    @Test
    public void testEmptyRegistration() {
        System.out.println("Testing Empty Registration");
        Assert.assertFalse(obj.register("", "", ""));
        System.out.println("Empty Registration Test Passed");
        System.out.println();
    }
    @Test
    public void testInvalidEmail() {
        System.out.println("Testing Invalid Email");
        Assert.assertFalse(
            obj.register("Yash", "yashgmail.com", "12345"));
        System.out.println("Invalid Email Test Passed");
        System.out.println();
    }
}
