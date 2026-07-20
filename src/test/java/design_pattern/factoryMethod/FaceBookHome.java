package seleniumm.DesignPatterns.Factory;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FaceBookHome {

    private WebDriver driver;

    @FindBy(xpath = "//span[contains(text(), 'Facebook')]")
    private WebElement welcomeMessage;

    // Constructor
    public FaceBookHome(WebDriver driver) {
        this.driver = driver;

        // Initialize PageFactory
        PageFactory.initElements(driver, this);
    }
}