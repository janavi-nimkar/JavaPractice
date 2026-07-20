package ElearnTask;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingletonTask {
    private static SingletonTask instance = null;
    private WebDriver driver;

    private SingletonTask() {
        WebDriverManager.chromedriver().setup();
        this.driver = new ChromeDriver(); // Change to desired browser if needed
    }

    public static SingletonTask getInstance() {
        if (instance == null) {
            instance = new SingletonTask();
        }
        return instance;
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
            instance = null;
        }
    }
}

