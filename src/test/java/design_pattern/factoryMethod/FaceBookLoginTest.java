package design_pattern.factoryMethod;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import seleniumm.DesignPatterns.Factory.FaceBookHome;
//import seleniumm.DesignPatterns.Factory.FaceBookLogin;
//package design_pattern.factoryMethod.FaceBookLogin;


public class FaceBookLoginTest {

    @Test
    public void testFacebookLogin(){
        WebDriver driver = DriverSingleton.getInstance();

        driver.get("https://www.facebook.com/");

        FaceBookHome home = new FaceBookHome(driver);
        FaceBookLogin logIn = new FaceBookLogin(driver);

        logIn.enterEmail("janavi@gmail.com");
        logIn.enterPassword("janavi");
        logIn.clickLogin();

        driver.quit();

    }
}