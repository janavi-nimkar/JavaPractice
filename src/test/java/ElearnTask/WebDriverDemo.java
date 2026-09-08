package ElearnTask;


interface WebDriverDemo {

    void launch();
    void close();
}

class ChromeBrowser implements WebDriverDemo  {

    @Override
    public void launch() {
        System.out.println("Launching Chrome");
    }

    @Override
    public void close() {
        System.out.println("Closing Chrome");
    }
}

class FirefoxBrowser implements WebDriverDemo {

    @Override
    public void launch() {
        System.out.println("Launching Firefox");
    }

    @Override
    public void close() {
        System.out.println("Closing Firefox");
    }

}

class BrowserFactory {

    static WebDriverDemo getBrowser(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            return new ChromeBrowser();
        }

        if (browser.equalsIgnoreCase("firefox")) {
            return new FirefoxBrowser();
        }

        throw new IllegalArgumentException("Invalid browser");
    }

    public static void main(String[] args) {

        WebDriverDemo chrome = BrowserFactory.getBrowser("chrome");
        chrome.launch();
        chrome.close();

        WebDriverDemo firefox = BrowserFactory.getBrowser("firefox");
        firefox.launch();
        firefox.close();
    }
}


