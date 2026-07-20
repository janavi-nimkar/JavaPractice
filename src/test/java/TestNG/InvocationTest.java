package TestNG;

import org.testng.annotations.Test;

public class InvocationTest {

    @Test(invocationCount = 5)
    public void testMethod() {
        System.out.println("Test method executed");
    }

    @Test(invocationCount = 5,enabled = false)
    public void testView() {
        System.out.println("Test method executed");
    }
}

