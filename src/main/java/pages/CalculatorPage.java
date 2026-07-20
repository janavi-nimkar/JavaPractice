package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CalculatorPage {
    private WebDriver driver;

    // Locators
    private By searchBox = By.name("q");
    private By searchButton = By.name("btnK");
    private By computeEngineButton = By.xpath("//div[text()='Compute Engine']");
    private By addToEstimateButton = By.xpath("//button[text()='Add to Estimate']");
    private By numberOfInstancesInput = By.id("input_1");
    private By osDropdown = By.xpath("//md-select[@placeholder='Operating System / Software']");
    private By provisioningModelDropdown = By.xpath("//md-select[@placeholder='Provisioning model']");
    private By machineFamilyDropdown = By.xpath("//md-select[@placeholder='Machine family']");
    private By seriesDropdown = By.xpath("//md-select[@placeholder='Series']");
    private By machineTypeDropdown = By.xpath("//md-select[@placeholder='Machine type']");
    private By addGPUsCheckbox = By.xpath("//md-checkbox[@aria-label='Add GPUs']");
    private By gpuTypeDropdown = By.xpath("//md-select[@placeholder='GPU type']");
    private By numberOfGPUsInput = By.id("input_2");
    private By localSSDDropdown = By.xpath("//md-select[@placeholder='Local SSD']");
    private By datacenterLocationDropdown = By.xpath("//md-select[@placeholder='Datacenter location']");
    private By committedUsageDropdown = By.xpath("//md-select[@placeholder='Committed usage']");
    private By emailEstimateButton = By.xpath("//button[text()='EMAIL ESTIMATE']");
    private By emailInput = By.id("input_5");
    private By totalEstimatedCost = By.xpath("//b[text()='Total Estimated Cost:']//following-sibling::b");

    public CalculatorPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchForCalculator() {
        driver.findElement(searchBox).sendKeys("Google Cloud Platform Pricing Calculator");
        driver.findElement(searchButton).click();
        driver.findElement(By.xpath("//h3[contains(text(), 'Google Cloud Platform Pricing Calculator')]")).click();
    }

    public void fillOutForm() {
        driver.findElement(numberOfInstancesInput).sendKeys("4");
        driver.findElement(osDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'Free: Debian, CentOS, CoreOS, Ubuntu')]")).click();
        driver.findElement(provisioningModelDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'Regular')]")).click();
        driver.findElement(machineFamilyDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'General purpose')]")).click();
        driver.findElement(seriesDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'N1')]")).click();
        driver.findElement(machineTypeDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'n1-standard-8')]")).click();
        driver.findElement(addGPUsCheckbox).click();
        driver.findElement(gpuTypeDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'NVIDIA Tesla V100')]")).click();
        driver.findElement(numberOfGPUsInput).sendKeys("1");
        driver.findElement(localSSDDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'2x375 Gb')]")).click();
        driver.findElement(datacenterLocationDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'Frankfurt (europe-west3)')]")).click();
        driver.findElement(committedUsageDropdown).click();
        driver.findElement(By.xpath("//md-option[contains(text(),'1 Year')]")).click();
        driver.findElement(addToEstimateButton).click();
    }

    public String getEstimatedCost() {
        return driver.findElement(totalEstimatedCost).getText();
    }

    public void emailEstimate(String email) {
        driver.findElement(emailEstimateButton).click();
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(By.xpath("//button[text()='SEND EMAIL']")).click();
    }
}
