package Selenium.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.platform.suite.api.SelectClasses;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;


public class Dropdown {
    public static void main(String[] args) {
//        WebDriverManager.chromedriver().setup();
        System.setProperty("webdriver.chrome.driver","C:\\Users\\janavichandrashekhar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://formstone.it/components/dropdown/demo/#:~:text=Explore%20the%20demo%20of%20Formstone%20Dropdown,");
        driver.manage().window().maximize();

//        WebElement ddown = driver.findElement(By.id("demo_basic"));
//         Select select =new Select(ddown);
//         select.selectByValue("1");
//         Thread.sleep(2000);


        driver.get("http://example.com/dropdown");
//        WebElement ddown = driver.findElement(By.id("dropdownId"));
//        Select select = new Select(ddown);
//        select.selectByVisibleText("Option Text");
//


    }
}
