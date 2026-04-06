package Utils;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;


// This class is responsible for creating and managing the WebDriver instances for different browsers. It provides a method to start a browser based on the specified browser name and navigate to a given URL.
// The method supports Chrome, Firefox, and Edge browsers, and it maximizes the browser window before navigating to the URL.
public class BrowserFactory {


    public static WebDriver startBrowser(String browserName, String url, boolean headless) {

        WebDriver driver;

        if (browserName.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless");
                options.addArguments("--window-size=1920,1080");
            }

            driver = new ChromeDriver(options);

        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browserName.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
        } else {
            driver = new InternetExplorerDriver();
        }


        driver.manage().window().setSize(new Dimension(1920,1080));
        driver.get(url);
        return driver;
    }
}
