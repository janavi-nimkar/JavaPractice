package design_pattern.Singleton;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingletonPractice {
    private static SingletonPractice instance;
    WebDriver driver;
    private SingletonPractice() {
        driver = new ChromeDriver();
    }


    public static SingletonPractice getInstance() {
        if (instance == null) {
            instance = new SingletonPractice();
        }
        return instance;
    }
    public WebDriver getDriver() {
        return driver;
    }

}