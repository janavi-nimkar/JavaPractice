package Selenium.PageFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPFtest {

    private WebDriver driver;

    @Before
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/login");
    }

    @Test
    public void Test1(){

        LoginPageFactory lpg=new LoginPageFactory(driver);
        lpg.setUsername("janvi12");
        lpg.setpass("Janavi@123");
        lpg.setLogin();
    }
}
