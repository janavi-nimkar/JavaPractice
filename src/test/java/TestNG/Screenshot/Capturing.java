package TestNG.Screenshot;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class Capturing {
    private WebDriver driver;

    @BeforeMethod
    public void setup() throws IOException {
        WebDriverManager.chromedriver().setup();
       driver=new ChromeDriver();
       driver.manage().window().maximize();
    }

    @Test
    public void Test() throws IOException {
        driver.get("https://www.saucedemo.com/");
        Screenshot.captureScreenshot(driver,"Selenium/download.jpg");
    }

}
