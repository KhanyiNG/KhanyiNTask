package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Scroll {
    private WebDriver driver;
    private JavascriptExecutor js;

    public Scroll(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
    }

    public void scrollDown(int pixels) {
        js.executeScript("window.scrollBy(0, " + pixels + ");");
    }

    public void scrollUp(int pixels) {
        js.executeScript("window.scrollBy(0, -" + pixels + ");");
    }

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToElementWithOffset(WebElement element, int offset) {
        js.executeScript("arguments[0].scrollIntoView(true); window.scrollBy(0, " + offset + ");", element);
    }

    public void scrollHorizontally(int pixels) {
        js.executeScript("window.scrollBy(" + pixels + ", 0);");
    }

    public void scrollUntilElementVisible(By locator, int maxAttempts) {
        for (int i = 0; i < maxAttempts; i++) {
            try {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    scrollToElement(element);
                    break;
                }
            } catch (Exception e) {
                scrollDown(300);
            }
        }
    }
}
