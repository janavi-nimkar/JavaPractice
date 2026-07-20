package TestNG;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderLoginTest {
    @Test(dataProvider = "loginTestData")
    public void TestLogin(String userName, String password) throws Exception {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");
        driver.manage().window().maximize();

        driver.findElement(By.id("user-name")).sendKeys(userName);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(5000);
        driver.quit();
    }

    @DataProvider(name = "loginTestData")
    public Object[][] loginData() {
        Object[][] data = new Object[2][2];
        data[0][0] = "problem_user";
        data[0][1] = "secret_sauce";

        data[1][0] = "Admin";
        data[1][1] = "test123";
        return data;
    }
}