package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Starting test");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped ");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Finished all tests in ");
    }
}

