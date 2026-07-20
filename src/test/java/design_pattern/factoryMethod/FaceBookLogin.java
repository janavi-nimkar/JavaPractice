package design_pattern.factoryMethod;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;


public class FaceBookLogin {

    private WebDriver driver;

    //webelement by page factory

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "pass")
    private WebElement passwordField;

    @FindBy(name = "login")
    private WebElement loginButton;

    public FaceBookLogin(WebDriver driver) {
        this.driver = driver;

        //initialize page factory


    }

    // Methods to interact with the page
    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();

    }
}