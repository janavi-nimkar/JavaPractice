package score;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Matchscore {
    private static WebDriver driver;

    @BeforeTest
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void getPointsAsRequired(){
        driver.get("https://www.iplt20.com/points-table/men");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody[@id = 'pointsdata']/tr")));
        List<WebElement> allRows = driver.findElements(By.xpath("//tbody[@id = 'pointsdata']/tr"));

        class ScoreCard{
            String teamName, win, lose;
            public ScoreCard(String teamName, String win, String lose){
                this.teamName = teamName;
                this.win = win;
                this.lose = lose;
            }

            public String getTeamName() {
                return teamName;
            }

            public String getWin() {
                return win;
            }

            public String getLose() {
                return lose;
            }
        }
        Map<String,List<String>> teamByWinLoss = new HashMap<>();

        for(int i= 0; i<allRows.size();i++){

            String teamName = driver.findElements(By.xpath("//td[3]")).get(i).getText();
            String w = driver.findElements(By.xpath("//td[5]")).get(i).getText();
            String l = driver.findElements(By.xpath("//td[6]")).get(i).getText();
            String key = w + "-" + l;

            teamByWinLoss.putIfAbsent(key, new ArrayList<>());
            teamByWinLoss.get(key).add(teamName.toLowerCase());
        }

        for(Map.Entry<String,List<String>> entry : teamByWinLoss.entrySet()){
            if(entry.getValue().size()>1){
                System.out.println("Teams with " + entry.getKey() + "(W-L)" + entry.getValue());
            }

        }

    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}