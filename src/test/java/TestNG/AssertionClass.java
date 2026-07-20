package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionClass {
    @Test
    public void testAssertion() {
        String expected = "Hello";
        String actual = "Helo";
        Assert.assertNotEquals(expected, actual, "Strings are not equal!");
    }
}