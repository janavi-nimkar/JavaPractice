package PageObjectModel;

import annotation.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class First {
    public static void main(String[] args) {

            WebDriverManager.chromedriver().setup();
            ChromeDriver driver = new ChromeDriver();
            driver.get(" https://www.google.com");

            ElementPages.textbox(driver).sendKeys("Epam Systems", Keys.ENTER);
            ElementPages.button(driver).click();

//        driver.findElement(By.name("q")).sendKeys("Epam");
//        driver.findElement(By.name("btnK")).click();


    }
}

