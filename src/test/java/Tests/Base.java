package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.DashboardPage;
import Utils.BrowserFactory;
import Utils.Scroll;
import Utils.TakeScreenshots;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;



//Purpose of this class is to initialize the WebDriver, Page Objects, and any other common utilities that will be used across multiple test classes.
// By centralizing this setup in a base class, we can avoid code duplication and ensure that all tests have access to the necessary resources without having to initialize them individually in each test class.
public class Base {

    //why do we have the protected access modifier for the WebDriver and Page Objects?
    // The protected access modifier allows the WebDriver and Page Objects to be accessible
    // within the Base class and any subclasses that extend it. This means that any test
    // class that extends the Base class can directly use the WebDriver and Page Objects
    // without needing to reinitialize them. It promotes code reuse and ensures that all
    // test classes have access to the same instances of WebDriver and Page Objects, which
    // is essential for maintaining consistency across tests.
    protected WebDriver driver;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected DashboardPage dashboardPage;
    protected TakeScreenshots takeScreenshots;
    protected Scroll scroll;

    @BeforeClass
    public void setUp() {
        //what is the headless mode? It is a way to run a browser without a graphical user
        // interface (GUI). In headless mode, the browser operates in the background without
        // displaying any windows or user interface elements. This is particularly useful
        // for automated testing, as it allows tests to run faster and more efficiently
        // without the overhead of rendering a GUI. By setting the "headless" system property
        // , we can control whether the browser runs in headless mode or not, making it
        // flexible for different testing environments and scenarios.
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        driver = BrowserFactory.startBrowser("chrome","https://www.ndosiautomation.co.za/",headless);

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        scroll = new Scroll(driver);

        PageFactory.initElements(driver, homePage);
        PageFactory.initElements(driver, loginPage);
        PageFactory.initElements(driver, dashboardPage);

        takeScreenshots = new TakeScreenshots();


    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


//public class Base {
//
//    BrowserFactory browserFactory = new BrowserFactory();
//
//    final WebDriver driver = browserFactory.startBrowser("chrome","https://www.ndosiautomation.co.za/");
//
//    HomePage homePage = PageFactory.initElements(driver, HomePage.class);
//    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
//    TakeScreenshots takeScreenshots = new TakeScreenshots();
//}
