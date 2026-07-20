package design_pattern.factoryMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class DriverSingleton {

    private static WebDriver instance;

    private DriverSingleton() {}

    public synchronized static WebDriver getInstance() {
        if (instance == null) {
            instance = new EdgeDriver();
            instance.manage().window().maximize();
        }
        return instance;
    }

    public void display(){
        System.out.println("Display Singleton");
    }

}

