package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

//Class is not part of the framework, it is just a basic test to login to the website and verify that the user is logged in successfully by checking for the presence of a specific element on the page and asserting that the text is as expected.
public class loginwithme {

    WebDriver driver;

    @Test
    public void loginWithValidDetails() throws InterruptedException {

        // Set the path to the ChromeDriver
        driver = new ChromeDriver();

        // Navigate to the website
        driver.get("https://www.ndosiautomation.co.za/");
        // Maximize the browser window
        driver.manage().window().maximize();
        // Click on the login button - using the correct XPath
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        //Enter valid email and password, then click the login button
        //Find the email input field by its ID
        driver.findElement(By.id("login-email")).sendKeys("ngomakhanyi88@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Khanyisile@21");
        driver.findElement(By.id("login-submit")).click();
        Thread.sleep(5000);
        // Verify that the user is logged in by checking for the presence of a specific element on the page
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();
        String myCoursesText = driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).getText();
        System.out.println(myCoursesText);
        // Assert that the text is as expected
        Assert.assertEquals(myCoursesText, "Welcome back, Khanyisile! \uD83D\uDC4B");


    }
}
