package Selenium.ui;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.ExpectedConditions;

public class HandleAlertExample {
    public static void main(String[] args) {
        // Set the path to the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver();
        
        try {
            // Navigate to a page that triggers an alert
            driver.get("http://example.com/alert"); // Replace with your URL
//
//            // Wait for the alert to be present
//            WebDriverWait wait = new WebDriverWait(driver, 10);
//            wait.until(ExpectedConditions.alertIsPresent());
//
//            // Switch to the alert
            Alert alert = driver.switchTo().alert();

            // Get alert text
            String alertText = alert.getText();
            System.out.println("Alert text: " + alertText);

            // Accept the alert
            alert.accept();

            // If you want to dismiss instead, use:
            // alert.dismiss();

            // If it's a prompt and you need to send keys:
            // alert.sendKeys("Your input");
            // alert.accept(); // or alert.dismiss();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the driver
            driver.quit();
        }
    }
}
