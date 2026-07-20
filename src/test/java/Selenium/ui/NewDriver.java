package Selenium.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewDriver {

    @Test
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");
        driver.manage().window().maximize();;





        //Locator
        driver.findElement(By.id("user-name")).sendKeys("Janavi");
//        driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("Janavi");
//        driver.findElement(By.className("form_input")).sendKeys("Janavi");
//        driver.findElement(By.name("user-name")).sendKeys("Janavi");
//        driver.findElement(By.cssSelector("#user-name")).sendKeys("Janavi");
//        driver.findElement(By.tagName("input")).sendKeys("Janavi");


        //WebElements Methods
        driver.findElement(By.id("password")).sendKeys("1234");
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).click();
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).getAttribute("width"));
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).getSize());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).getLocation());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).getText());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).getTagName());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).isDisplayed());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).isSelected());
        System.out.println(driver.findElement(By.xpath("//*[@id=\"user-name\"]")).isEnabled());
        ;














//        driver.close();
    }
}
