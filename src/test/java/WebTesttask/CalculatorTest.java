package WebTesttask;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.CalculatorPage;
import utils.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

public class CalculatorTest {
    private WebDriver driver;
    private CalculatorPage calculatorPage;

    @BeforeClass
    public void setUp() {
        System.setProperty("WebDriver.chrome.driver", "\"C:\\webdrivers\\chromedriver.exe\"");
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);// Update with your ChromeDriver path
        driver = new ChromeDriver();
        driver.get("https://cloud.google.com/");
        calculatorPage = new CalculatorPage(driver);
    }

    @Test
    public void testGoogleCloudPricingCalculator() {
        try {
            calculatorPage.searchForCalculator();
            calculatorPage.fillOutForm();
            String estimatedCost = calculatorPage.getEstimatedCost();

            // Send estimate to a temporary email
            String tempEmail = "generated-email@yopmail.com"; // Generate email dynamically
            calculatorPage.emailEstimate(tempEmail);

            // Wait for the email and verify (implementation depends on email service)
            // Add your email verification logic here

            // Example assertion
            Assert.assertTrue( estimatedCost.contains("USD"), "Estimated cost does not match");
        } catch (Exception e) {
            takeScreenshot();
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    public void takeScreenshot() {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            Files.copy(screenshot.toPath(), Paths.get("screenshots/screenshot-" + System.currentTimeMillis() + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

