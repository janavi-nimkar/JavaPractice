package ElearnTask;

public class RunBrowsers {

    public static void main(String[] args) {
        // Call Chrome
        WebDriverDemo chrome = BrowserFactory.getBrowser("chrome");
        chrome.launch();
        chrome.close();

        // Call Firefox
        WebDriverDemo firefox = BrowserFactory.getBrowser("firefox");
        firefox.launch();
        firefox.close();
    }
}
