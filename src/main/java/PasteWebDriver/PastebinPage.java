package PasteWebDriver;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PastebinPage {
    private WebDriver driver;

    // Locators
    private By codeInput = By.id("postform-text");
    private By expirationDropdown = By.id("select2-postform-expiration-container");
    private By tenMinutesOption = By.xpath("//li[text()='10 Minutes']");
    private By titleInput = By.id("postform-name");
    private By submitButton = By.xpath("//button[text()='Create New Paste']");

    public PastebinPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCode(String code) {
        driver.findElement(codeInput).sendKeys(code);
    }

    public void selectExpiration() {
        driver.findElement(expirationDropdown).click();
        driver.findElement(tenMinutesOption).click();
    }

    public void enterTitle(String title) {
        driver.findElement(titleInput).sendKeys(title);
    }

    public void submit() {
        driver.findElement(submitButton).click();
    }
}