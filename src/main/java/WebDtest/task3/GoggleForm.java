package WebDtest.task3;


import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Set;


public class GoggleForm {
    WebDriver driver ;
    public GoggleForm(WebDriver driver){
        this.driver = driver;
    }
    public void noofinstance(String s){
        driver.findElement(By.xpath("//input[@value='1']")).clear();
        driver.findElement(By.xpath("//input[@value='1']")).sendKeys(s);

    }
    public void setos(){
        driver.findElement(By.xpath("//span[text()='Free: Debian, CentOS, CoreOS, Ubuntu or BYOL (Bring Your Own License)']//ancestor::div[2]")).click();
        driver.findElement(By.xpath("//span[text()='Free: Debian, CentOS, CoreOS, Ubuntu or BYOL (Bring Your Own License)']//ancestor::li")).click();


    }
    public void MachineFamily(){
        driver.findElement(By.xpath("//span[text()='General Purpose']//ancestor::div[2]")).click();
        driver.findElement(By.xpath("//span[text()='General Purpose']//ancestor::li")).click();
    }

    public void machineType(){
        driver.findElement(By.xpath("//span[text()='n1-standard-8']//ancestor::div[2]")).click();
        driver.findElement(By.xpath("//span[text()='n1-standard-8']//ancestor::li")).click();

    }
    public void Addgpuenable(){
        driver.findElement(By.xpath("(//button[@role='switch'])[6]")).click();
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void GpuModel(){
        driver.findElement(By.xpath("//span[text()='2x375 GB']//ancestor::div[2]")).click();
        driver.findElement(By.xpath("//span[text()='2x375 GB']//ancestor::li")).click();


    }
    public void ssd(){
        driver.findElement(By.xpath("//span[text()='2x375 GB']//ancestor::div[2]")).click();
        driver.findElement(By.xpath("//span[text()='2x375 GB']//ancestor::li")).click();


    }
    public void discount(){
        driver.findElement(By.xpath("//label[text()='1 year']")).click();
    }

    public void clickshear(){
        driver.findElement(By.xpath("//span[text()='Share']//ancestor::button")).click();
    }
    public void openestimatesummary(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10 seconds timeout

        WebElement openEstimateSummaryLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Open estimate summary']")));
        openEstimateSummaryLink.click();
    }
    public void switchtowin(){
        String mainWindow = driver.getWindowHandle();
        Set<String> windowHandles = driver.getWindowHandles();
        for (String s:windowHandles) {
            if(s!=mainWindow){
                driver.switchTo().window(s);
            }
        }
    }
    public void addtoestimate(){


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(By.xpath("//span[contains(text(), 'Add to estimate')]")).click();
        WebElement computeeng=driver.findElement(By.xpath("//div[@class=\"JREjNb\"]//child::div[1]//child::div"));
        computeeng.click();


    }


}
