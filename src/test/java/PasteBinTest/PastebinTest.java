package PasteBinTest;


import PasteWebDriver.PastebinPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class PastebinTest {
    private WebDriver driver;
    private PastebinPage pastebinPage;

    @Before
    public void setUp() {
        // Set the path to the ChromeDriver executable
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://pastebin.com/");
        pastebinPage = new PastebinPage(driver);
    }

    @Test
    public void createNewPaste() {
        pastebinPage.enterCode("Hello from WebDriver");
        pastebinPage.selectExpiration();
        pastebinPage.enterTitle("helloweb");
        pastebinPage.submit();
        // Add assertions here to verify the paste was created successfully
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}