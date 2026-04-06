package Tests;

import Utils.ReadFromFile;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;


//purpose of this class is to run the same test cases as NdosiTests but with a different set of data, which is read from the same file but with different keys.
// This is to demonstrate data-driven testing and to ensure that the application can handle different sets of data without any issues.
public class KhanyiTests extends Base {


  @Test
  public void verifyHomePageIsDisplayed() {
      homePage.verifyHomePageIsDisplayed();
      takeScreenshots.takeSnapShots(driver, "HomePageScreenshot001");

  }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayed")
    public void clickLoginButton() {
        homePage.clickLoginButton();
    }

    @Test(dependsOnMethods = "clickLoginButton")
    public void userEnterEmail() {
        loginPage.enterEmail(ReadFromFile.email);
    }

    @Test(dependsOnMethods = "userEnterEmail")
    public void userEnterPassword() {
        loginPage.enterPassword(ReadFromFile.password);
    }

    @Test(dependsOnMethods = "userEnterPassword")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
    }

    @Test(dependsOnMethods = "userClicksLoginButton")
    public void loginPageIsDisplayed() {
        loginPage.verifyLoginPageIsDisplayed();
    }



    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}
