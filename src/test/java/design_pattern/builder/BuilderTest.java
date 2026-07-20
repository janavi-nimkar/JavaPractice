package design_pattern.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class BuilderTest {
    WebDriver driver;
    @Test
    public  void get(){
        driver=new Builder().maximize().setIncognito().setup();
        driver.get("https://youtube.com");
    }
}
