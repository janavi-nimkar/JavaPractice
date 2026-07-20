package design_pattern.Singleton;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import utils.DriverSingleton;
import static org.junit.Assert.*;

// Thread-safe Singleton class
class SingletonClass {
    private static SingletonClass instance;

    private SingletonClass() {
        // Private constructor
    }

    public static synchronized SingletonClass getInstance() {
        if (instance == null) {
            instance = new SingletonClass();
        }
        return instance;
    }
}

// Singleton Test class
public class Singleton {
    
//    @Test
//    public void testSingletonInstance() {
//        SingletonClass instance1 = SingletonClass.getInstance();
//        SingletonClass instance2 = SingletonClass.getInstance();
//
//        // Both should be the same object
//        assertSame("Instances should be identical", instance1, instance2);
//    }
//
//    @Test
//    public void testSingletonNotNull() {
//        SingletonClass instance = SingletonClass.getInstance();
//        assertNotNull("Singleton instance should not be null", instance);
//    }
    
//    @Test
//    public void testMultipleCallsSameInstance() {
//        SingletonClass inst1 = SingletonClass.getInstance();
//        SingletonClass inst2 = SingletonClass.getInstance();
//        SingletonClass inst3 = SingletonClass.getInstance();
//
//        assertTrue("All instances should be the same", inst1 == inst2 && inst2 == inst3);
//    }
//
//    @Test
//    public void testDriverSingletonInstance() {
//        WebDriver driver1 = DriverSingleton.getInstance().getDriver();
//        WebDriver driver2 = DriverSingleton.getInstance().getDriver();
//
//        // Both should be the same WebDriver object
//        assertSame("Driver instances should be identical", driver1, driver2);
//
//        // Cleanup
//        DriverSingleton.getInstance().quitDriver();
//    }
    
    @Test
    public void testDriverSingletonNotNull() {
        WebDriver driver = DriverSingleton.getInstance().getDriver();
        assertNotNull("Driver instance should not be null", driver);
        
        // Cleanup
        DriverSingleton.getInstance().quitDriver();
    }
}

