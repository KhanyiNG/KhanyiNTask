package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

// It will contain methods and elements specific to the Home Page,
public class HomePage {

    WebDriver driver;
    //Verify that the home page is displayed
    @FindBy(id = "overview-hero")
    WebElement verify_homePage;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")
    WebElement loginButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //How did you fix this ?
    // I added the @FindBy annotation to the loginButton element, specifying the correct XPath to locate it on the page.
    // This allows Selenium to find and interact with the login button when the clickLoginButton() method is called.
    public void clickLoginButton() {
        loginButton.click();
    }

    public void verifyHomePageIsDisplayed() {

        verify_homePage.isDisplayed();
    }

}
