package Selenium.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class DragDrop {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver=new ChromeDriver();
//        driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml5_draganddrop");
//        driver.manage().window().maximize();
//
//        WebElement drag=driver.findElement(By.id("div1"));
//        WebElement drop=driver.findElement(By.id("drag1"));
//
//        Actions action =new Actions(driver);
//        action.dragAndDrop(drag,drop).perform();

        driver.get("https://jqueryui.com/droppable/");
        driver.manage().window().maximize();

        WebElement drag=driver.findElement(By.id("draggable"));
        WebElement drop=driver.findElement(By.id("droppable"));

        Actions action =new Actions(driver);
        action.dragAndDrop(drag,drop).perform();



    }
}
