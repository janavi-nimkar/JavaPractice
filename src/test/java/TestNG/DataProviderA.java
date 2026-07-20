package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderA {
    
    @DataProvider
    public Object[][] loginData(){
        return new Object[][] {
                new Object[]{"Janavi", 123},
                new Object[]{"Tanavi", 345}
        };
    }
    
    @Test(dataProvider = "loginData")
    public void loginTest( String name, int password){
        System.out.println(name);
        System.out.println(password);
    }
}
