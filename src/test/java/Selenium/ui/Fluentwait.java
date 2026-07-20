package Selenium.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class Fluentwait {
@Test
    public  void test() {

    WebDriverManager.chromedriver().setup();
    ChromeDriver driver = new ChromeDriver();
    driver.get("");
    driver.manage().window().maximize();


    Wait<ChromeDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(20))
            .pollingEvery(Duration.ofSeconds(1))
            .ignoring(NoSuchElementException.class)
            .ignoring(TimeoutException.class);

    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("element")));


    Wait<ChromeDriver> wait1=new FluentWait<>(driver);


    }
}
