package PageObjectModel;

//import org.bouncycastle.pqc.legacy.math.linearalgebra.ByteUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static Selenium.FirstCase.driver;

public class ElementPages {

    private static WebElement element=null;

    public static WebElement textbox(WebDriver driver){
        element= driver.findElement(By.name("q"));
//        element.sendKeys("Epam Systems");
        return element;
    }
    public static WebElement button(WebDriver driver){
        element= driver.findElement(By.name("btnK"));
        return element;
    }


}
