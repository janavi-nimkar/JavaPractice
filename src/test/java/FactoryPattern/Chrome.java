package FactoryPattern;

import org.openqa.selenium.WebDriver;

public class Chrome implements Browser {

    @Override
    public WebDriver CreateDriver() {
        return null;
    }
}
