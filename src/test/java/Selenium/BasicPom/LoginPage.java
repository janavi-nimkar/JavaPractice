package Selenium.BasicPom;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Locale;
//import org.openqa.selenium.support.FindBy;

public class LoginPage {

    private WebDriver driver;


    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

//    private void scroll(WebElement element){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView(true);", element);
//    }

    private void scroll(WebElement element){
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",element);
    }

    public void setUserName(){
        WebElement username = driver.findElement(By.id("userName"));
        username.sendKeys(" Janavi ");
    }

    public void setPasswordd(){


        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("janavi12");
    }

    public void submit(){
        WebElement loginButton = driver.findElement(By.id("login"));
        loginButton.click();
    }
}
