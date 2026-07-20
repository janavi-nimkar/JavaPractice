package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage1 {
    private WebDriver driver;
    private static WebElement usernameField;
    private static WebElement passwordField;
    private static WebElement loginButton;

    public LoginPage1(WebDriver driver) {
        this.driver = driver;
        this.usernameField = driver.findElement(By.id("user-name"));
        this.passwordField = driver.findElement(By.id("password"));
        this.loginButton = driver.findElement(By.id("login-button"));
    }

    public void login(String username, String password) {
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();
    }
}

