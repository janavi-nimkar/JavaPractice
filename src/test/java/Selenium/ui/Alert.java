package Selenium.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com");
        driver.manage().window().maximize();
//        WebElement frame1=driver.findElement(By.id("iframecontainer"));
//        driver.switchTo().frame(frame1);
//        driver.findElement(By.xpath("/html/body")).click();
        String alertText =driver.switchTo().alert().getText();
        System.out.println(alertText);
//        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        // Switch to the alert
//        Alert alert = driver.switchTo().alert();


    }
}