package PageObjectModel;

import org.apache.hc.core5.function.Factory;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Loginpage {
        private WebDriver driver;

        @FindBy(id = "user-name")
        private WebElement usernameField;

        @FindBy(id = "password")
        private WebElement passwordField;

        @FindBy(id = "login-button")
        private WebElement loginButton;

        public Loginpage(WebDriver driver) {
            this.driver = driver;
        }

        public void login(String username, String password) {
            usernameField.sendKeys(username);
            passwordField.sendKeys(password);
            loginButton.click();
        }
    }



