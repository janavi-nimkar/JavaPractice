package PageObjectModel;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//Singleton design pattern

public class DriverManager {
    private static DriverManager instance;
    private WebDriver driver;
    @Test
    public void DriverManager() {
//        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
//        this.driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver=new ChromeDriver();
        driver.get("");
    }

    public static DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    public WebDriver getDriver() {
        return driver;
    }
}
