package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Selenium {

    private WebDriver driver;

    @Before
    public void setup(){
//        System.setProperty("webdriver.chrome.driver","C:\\Users\\janavichandrashekhar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriverManager.chromedriver().setup();
        driver =new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void openUi(){
        driver.get("https://demoqa.com/automation-practice-form");
        driver.findElement(By.id("firstName")).sendKeys("Janavi");
//        driver.findElement(By.id("firstName")).sendKeys("Janu");
        driver.findElement(By.id("lastName")).sendKeys("Nimkar");
//        driver.findElement(By.id("last")).sendKeys("Nimkar");
        driver.findElement(By.id("userEmail")).sendKeys("janavi@gmail.com");
//        driver.findElement(By.xpath("//*[@id=\"gender-radio-2\"]"));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderRadioButton);
//        WebElement genderRadioButton = driver.findElement(By.xpath("//*[@id=\"gender-radio-2\"]"));
        WebElement genderRadioButton = driver.findElement(By.id("gender-radio-2"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderRadioButton);
//
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement genderRadioButton1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("gender-radio-2")));
        genderRadioButton.click();


        driver.close();

    }

//    @After
//    public void teardown(){
////        driver.close();
//    }

}
