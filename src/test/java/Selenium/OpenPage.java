package Selenium;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.gracia.wb.WebDrivermaneger;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenPage {
    WebDriver driver=new ChromeDriver();
//      WebDriver driver;
//    private static final By firstName = By.xpath("//input[@placeholder=\"First Name\"]");

    @Test
    public void enterfirstName() {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\janavichandrashekhar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//        WebDriverManeger.chromedriver.setup();
        driver.get("https://demoqa.com/automation-practice-form");
        driver.findElement(By.xpath("//*[@id=\"firstName\"]")).sendKeys("Janavi");
        driver.findElement(By.xpath("//*[@id=\"lastName\"]")).sendKeys("Nimkar");


        String firstNameValue = driver.findElement(By.xpath("//*[@id=\"firstName\"]")).getAttribute("value");
        String lastNameValue = driver.findElement(By.xpath("//*[@id=\"lastName\"]")).getAttribute("value");
        assert firstNameValue.equals("Janavi");
        assert lastNameValue.equals("Nimkar");

        driver.close();

        //Parent
        //form[@id="userForm"]//parent::div
        //div[@class="practice-form-wrapper"]//parent::div

        //child
        ////div[@class='mt-2 row']//child::div

        //child-or-self
        //div[@class='mt-2 row']//child::div[2]

        //self
        //div[@class='mt-2 row']//self::div

        //desendant
        //div[@class='mt-2 row']//descendant::div

        //Ancenstor
        //div[@class='mt-2 row']//ancestor::div

        //following
        //div[@class='mt-2 row']//following::div

        //preceding
        //div[@class='mt-2 row']//preceding::div

    }

}