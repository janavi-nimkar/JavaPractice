package Selenium.BasicPom;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import static utils.WebDriverManager.driver;

public class TestMain {

    @Test
    public void testing(){
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/login");

        LoginPage login = new LoginPage(driver);
        login.setUserName();
        login.setPasswordd();
        login.submit();

    }


}
