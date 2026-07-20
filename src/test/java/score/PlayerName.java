package score;

import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


public class PlayerName {
    private WebDriver driver;

    @BeforeTest
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void testing(){
        driver.get("https://www.iplt20.com/points-table/men");//https://www.iplt20.com/points-table/men/2024

        List<WebElement> rows=driver.findElements(By.xpath("//tbody[@id=\"pointsdata\"]/tr"));

        Set<String> playername =new LinkedHashSet<>();
        for(int i=0;i< rows.size();i++){
            playername.add(driver.findElements(By.xpath("//tbody[@id='pointsdata']//td[3]")).get(i).getText());
        }
        System.out.println("Teams : ");
        for(String name:playername){
            System.out.println(name);

        }////*[@id="pointsdata"]/tr[3]/td[3]/div/div/img

    }


//    @AfterTest
//    public void tearDown() throws InterruptedException {
//        Thread.sleep(2000);
//        driver.quit();
//    }

}
