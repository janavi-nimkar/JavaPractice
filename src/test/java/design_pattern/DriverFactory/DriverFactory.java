package design_pattern.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    public static WebDriver getDriver(String browser){

        switch(browser){

            case "chrome":
                return new ChromeDriver();

            case "firefox":
                return new FirefoxDriver();

            case "edge":
                EdgeOptions options = new EdgeOptions();
                return new EdgeDriver(options);

            default:
                throw new RuntimeException();
        }
    }

    static void main() {
        WebDriver driver =
                DriverFactory.getDriver("edge");
    }
}