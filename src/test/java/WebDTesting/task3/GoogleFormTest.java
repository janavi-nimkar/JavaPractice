package WebDTesting.task3;

import WebDtest.task3.GoggleForm;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class GoogleFormTest {
    WebDriver driver = new ChromeDriver();
    GoggleForm ob = new GoggleForm(driver);
    @Test
    @Order(1)
    public void open(){
        driver.get(" https://cloud.google.com/products/calculator");
        ob.addtoestimate();
        ob.noofinstance("4");
        ob.setos();
        ob.MachineFamily();
        ob.machineType();
        ob.Addgpuenable();
        ob.GpuModel();
        ob.discount();
        ob.clickshear();
        ob.openestimatesummary();
        ob.switchtowin();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String totalcost = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Total estimated cost']//following-sibling::div"))).getText();
        String insttime = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Instance-time']//following-sibling::span"))).getText();
        String machinetype = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Machine type']//following-sibling::span"))).getText();
        String gpuModel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='GPU Model']//following-sibling::span"))).getText();
        String Nogps = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Number of GPUs']//following-sibling::span"))).getText();
        String noofInstance = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Number of Instances']//following-sibling::span"))).getText();
        String Os = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Operating System / Software']//following-sibling::span"))).getText();
        String provisionM = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Provisioning Model']//following-sibling::span"))).getText();
        String addgps = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Add GPUs']//following-sibling::span"))).getText();
        String region = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Region']//following-sibling::span"))).getText();
        String Discount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Committed use discount options']//following-sibling::span"))).getText();

        assertEquals("$2,135.59",totalcost);
        assertEquals("2920 Hours",insttime);
        assertEquals("n1-standard-8, vCPUs: 8, RAM: 30 GB",machinetype);
        assertEquals("NVIDIA T4",gpuModel);
        assertEquals("1",Nogps);
        assertEquals("4",noofInstance);
        assertEquals("Free: Debian, CentOS, CoreOS, Ubuntu or BYOL (Bring Your Own License)",Os);
        assertEquals("Regular",provisionM);
        assertEquals("true",addgps);
        assertEquals("Iowa (us-central1)",region);
        assertEquals("None",Discount);



    }
//    @Test
//    @Order(2)
//    public void checksummary(){
//
//        ob.switchtowin();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        String totalcost = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Total estimated cost']//following-sibling::div"))).getText();
//        String insttime = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Instance-time']//following-sibling::span"))).getText();
//        String machinetype = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Machine type']//following-sibling::span"))).getText();
//        String gpuModel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='GPU Model']//following-sibling::span"))).getText();
//        String Nogps = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Number of GPUs']//following-sibling::span"))).getText();
//        String noofInstance = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Number of Instances']//following-sibling::span"))).getText();
//        String Os = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Operating System / Software']//following-sibling::span"))).getText();
//        String provisionM = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Provisioning Model']//following-sibling::span"))).getText();
//        String addgps = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Add GPUs']//following-sibling::span"))).getText();
//        String region = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Region']//following-sibling::span"))).getText();
//        String Discount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Committed use discount options']//following-sibling::span"))).getText();
//
//        assertEquals("$2,135.59",totalcost);
//        assertEquals("2920 Hours",insttime);
//        assertEquals("n1-standard-8, vCPUs: 8, RAM: 30 GB",machinetype);
//        assertEquals("NVIDIA T4",gpuModel);
//        assertEquals("1",Nogps);
//        assertEquals("4",noofInstance);
//        assertEquals("Free: Debian, CentOS, CoreOS, Ubuntu or BYOL (Bring Your Own License)",Os);
//        assertEquals("Regular",provisionM);
//        assertEquals("true",addgps);
//        assertEquals("Iowa (us-central1)",region);
//        assertEquals("None",Discount);
//
//
//
//    }
}
