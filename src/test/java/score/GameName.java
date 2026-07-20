package score;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


public class GameName {
    private static WebDriver driver;

    @BeforeTest
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void getTeamNames(){
        driver.get("https://www.iplt20.com/points-table/men/2024");
        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@id='pointsdata']/tr"));
        System.out.println(rows);
        Set<String> names = new LinkedHashSet<>();
        for(int i = 0; i< rows.size();i++){
            names.add(driver.findElements(By.xpath("//tbody[@id='pointsdata']//td[3]")).get(i).getText());
        }
        System.out.println("Teams : ");
        for(String name : names){
            System.out.println(name);
        }
    }
    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }


}