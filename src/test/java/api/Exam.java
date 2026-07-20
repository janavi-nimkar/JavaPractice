package api;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Exam {
    @Test
    public void test(){
       WebDriverManager.chromedriver().setup();
       ChromeDriver driver=new ChromeDriver();
        driver.manage();
        driver.get("https://www.google.com/");
        driver.findElement(By.linkText("Sign in")).click();
        driver.findElement(By.id("identifierId")).sendKeys("janavi.nimkar30@gmail.com");
        driver.findElement(By.partialLinkText("Next")).click();
        driver.findElement(By.xpath("//span[text()='Next']")).click();

//        driver.findElement(By.className("VfPpkd-vQzf8d")).click();

//        driver.findElement(By.xpath("//a[@aria-label='Sign in']")).click();
//        driver.findElement(By.cssSelector("a[aria-label='Sign in']")).click();
//        driver.findElement(By.partialLinkText("Sign in")).click();
//        driver.findElement(By.xpath("//span[text()='Sign in']/parent::a")).click();
//        driver.findElement(By.xpath("//*[text()='Sign in']")).click();// Not workinh
//        driver.findElement(By.xpath("//a[contains(text(),\"Sign in\")]")).click(); //Not working
    }

}
