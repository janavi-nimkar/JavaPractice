import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class UITest {

    @Test
    public void test(){
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com");
        driver.getTitle();
//        driver.findElement(By.xpath("//span[text()='Sign in']")).click(?);;
        driver.findElement(By.linkText("Sign in")).click();
        driver.findElement(By.id("identifierId")).sendKeys("janavi.nimkar30@gmail.com");
        driver.findElement(By.partialLinkText("Next")).click();


        //drowpdown - Select class
        WebElement select = driver.findElement(By.id("selectId"));
        Select dropdown= new Select(select);
        dropdown.selectByVisibleText("India");
        dropdown.selectByIndex(1);
        dropdown.deselectByIndex(2);
        dropdown.selectByValue("option 1");

        List <WebElement> option = dropdown.getOptions();
        for (WebElement opt : option){
            System.out.println(opt);
        }

        //Action Class- mouse action
        







    }
}
