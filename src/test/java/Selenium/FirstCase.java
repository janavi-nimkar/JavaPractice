package Selenium;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.support.ui.Select;

public class FirstCase<Select> {
    public static WebDriver driver = new ChromeDriver();

    @BeforeAll
    static void setup(){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\janavichandrashekhar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        driver.manage().window().maximize();
    }
    private void scroll(WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }


    @Test
    void openUI(){

        driver.get("https://demoqa.com/automation-practice-form");

        WebElement FirstName =driver.findElement(By.id("firstName"));
        FirstName.sendKeys("Janavi");

        WebElement LastName =driver.findElement(By.id("lastName"));
        LastName.sendKeys("Nimkar");

        WebElement phoneNumber = driver.findElement(By.id("userNumber"));
        phoneNumber.sendKeys("8605856802");

        WebElement email = driver.findElement(By.id("userEmail"));
        email.sendKeys("janavi@gmail.com");

        WebElement gender = driver.findElement(By.xpath("//label[contains(text(), 'Female')]"));
        gender.click();

        WebElement subjectsInput = driver.findElement(By.id("subjectsInput"));
        scroll(subjectsInput);
        subjectsInput.sendKeys("Maths");
        subjectsInput.sendKeys("\n");


        // Hobby
        WebElement hobbiesMusic = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-3']"));
        scroll(hobbiesMusic);
        hobbiesMusic.click();

        // Date of birth
        WebElement date = driver.findElement(By.id("dateOfBirthInput"));
        scroll(date);
        date.click();

//        WebElement month = driver.findElement(By.xpath("//select[@class = 'react-datepicker__month-select']"));
//        Select monthDropdown = new Select(month);
//        monthDropdown.selectByVisibleText("September");
//
//        WebElement year = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
//        Select yearDropdown = new Select(year);
//        yearDropdown.selectByVisibleText("2001");

        WebElement day = driver.findElement(By.xpath("//div[contains(@class, 'react-datepicker__day') and text()='30']"));
        day.click();

        // Current address
        WebElement currentAddress = driver.findElement(By.id("currentAddress"));
        scroll(currentAddress);
        currentAddress.sendKeys(" Shri Vaishno Inn, Madhapur, Hyderabad");


        // Picture
        WebElement picture = driver.findElement(By.id("uploadPicture"));
        scroll(picture);
        picture.sendKeys("C:\\Users\\janavichandrashekhar\\Downloads\\daylight-forest-glossy-443446.jpg");

        // State
        WebElement state = driver.findElement(By.id("state"));
        scroll(state);
        state.click();
        WebElement stateOption = driver.findElement(By.xpath("//div[contains(text(),'NCR')]"));
        stateOption.click();

        // City
        WebElement citySelect = driver.findElement(By.id("city"));
        scroll(citySelect);
        citySelect.click();
        WebElement cityOption = driver.findElement(By.xpath("//div[contains(text(),'Delhi')]"));
        cityOption.click();


    }

}