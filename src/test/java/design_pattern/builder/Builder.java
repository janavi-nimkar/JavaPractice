
package design_pattern.builder;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Builder {

    ChromeOptions options;

    Builder(){
        options=new ChromeOptions();
    }

    public  Builder setIncognito(){
        options.addArguments("--incognito");
        return this;
    }

    public Builder maximize(){
        options.addArguments("--start-maximized");
        return this;
    }
    public WebDriver setup(){

        return new ChromeDriver(options);
    }

}
