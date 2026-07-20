package ElearnTask;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class UserRegistrationTest {
    public static void main(String[] args) {

        WebDriver driver = SingletonTask.getInstance().getDriver();

        try {

            driver.get("https://formy-project.herokuapp.com/form");
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            User user = new User.UserBuilder()
                    .setUsername("Janavi")
                    .setPassword("janavi123")
                    .setEmail("janavinimkar@gmail.com")
                    .build();

            WebElement firstName = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("first-name")));
            WebElement lastName = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("last-name")));
            WebElement jobTitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("job-title")));
            WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("email")));
            WebElement passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("password")));
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(), 'Submit')]")));

            firstName.sendKeys(user.getUsername());
            lastName.sendKeys("Nimkar");
            jobTitle.sendKeys("Software Engineer");
            emailField.sendKeys(user.getEmail());
            passwordField.sendKeys(user.getPassword());

            submitButton.click();

            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SingletonTask.getInstance().closeBrowser();
        }
    }
}

