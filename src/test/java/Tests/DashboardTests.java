package Tests;

import Utils.ReadFromFile;
import org.openqa.selenium.Keys;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

// Purpose of this class is to test Dashboard navigation functionality after successful login
// It demonstrates the flow from login to dashboard navigation using dependent test methods
public class DashboardTests extends Base {

    @Test
    public void loginBeforeDashboardTests() {
        homePage.verifyHomePageIsDisplayed();
        takeScreenshots.takeSnapShots(driver, "HPScreenshot");
    }

    @Test(dependsOnMethods = "loginBeforeDashboardTests")
    public void clickLoginButtonTests() {

        homePage.clickLoginButton();

    }

    @Test(dependsOnMethods = "clickLoginButtonTests")
    public void loginTests() {
        // Enter credentials and login
        loginPage.enterEmail(ReadFromFile.email);
        loginPage.enterPassword(ReadFromFile.password);
        loginPage.clickLoginButton();
    }

    @Test(dependsOnMethods = "loginTests")
    public void verifyLoginSuccess() {
        // Verify login was successful
        loginPage.verifyLoginPageIsDisplayed();
        takeScreenshots.takeSnapShots(driver, "LSScreenshot");
    }

    @Test (dependsOnMethods = "verifyLoginSuccess")
    public void NavigateToLearnTab() throws InterruptedException {
        dashboardPage.clickLearnTab();
       Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "LTScreenshot");
    }

    @Test(dependsOnMethods = "NavigateToLearnTab")
    public void clickLearningMaterialsTab() throws InterruptedException {
        dashboardPage.clickLearningMaterialsTab();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "LMScreenshot");
    }

    @Test(dependsOnMethods = "clickLearningMaterialsTab")
    public void clickWebAutomationAdvanceTab() throws InterruptedException {
        dashboardPage.clickWebAutomationAdvanceTab();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "WAFScreenshot");
    }

    @Test(dependsOnMethods = "clickWebAutomationAdvanceTab")
    public void clickIFormRequirements() throws InterruptedException {
        dashboardPage.clickIFormRequirements();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "IFRScreenshot");
    }


    @Test(dependsOnMethods = "clickIFormRequirements")
    public void selectDeviceType() throws InterruptedException {
        scroll.scrollDown(200);
        dashboardPage.selectDeviceType("Phone");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "DeviceScreenshot");
    }

    @Test(dependsOnMethods = "selectDeviceType")
    public void selectBrand() throws InterruptedException {
        dashboardPage.selectBrand("Apple");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "BrandScreenshot");
    }

    @Test(dependsOnMethods = "selectBrand")
    public void selectStorage() throws InterruptedException {
        dashboardPage.selectStorage("128GB");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "StorageScreenshot");
    }

    @Test(dependsOnMethods = "selectStorage")
    public void selectColor() throws InterruptedException {
        dashboardPage.selectColor("Blue");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "ColorScreenshot");
    }

    @Test(dependsOnMethods = "selectColor")
    public void enterQuantity() throws InterruptedException {
        dashboardPage.QuantityField.click();

        // Press arrow up twice to reach 2
        dashboardPage.QuantityField.sendKeys(Keys.ARROW_UP);
        dashboardPage.QuantityField.sendKeys(Keys.ARROW_UP);

        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "QuantityScreenshot");
    }

    @Test(dependsOnMethods = "enterQuantity")
    public void AddressField() throws InterruptedException {
        dashboardPage.AddressField("123 Test Street");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "AddressScreenshot");
    }

    @Test(dependsOnMethods = "AddressField")
    public void clickNext() throws InterruptedException {
        scroll.scrollDown(500);
        Thread.sleep(3000);
        dashboardPage.clickNextButton();
        scroll.scrollDown(500);
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "OrderPreviewScreenshot");
    }

    @Test(dependsOnMethods = "clickNext")
    public void selectExpressShipping() throws InterruptedException {
        scroll.scrollUp(200);
        dashboardPage.selectExpressShipping();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "ExpressShippingScreenshot");
    }

    @Test(dependsOnMethods = "selectExpressShipping")
    public void selectWarranty() throws InterruptedException {
        dashboardPage.selectWarranty();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "WarrantyScreenshot");
    }

    @Test(dependsOnMethods = "selectWarranty")
    public void applyDiscount() throws InterruptedException {
        dashboardPage.applyDiscountCode("SAVE10");
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "DiscountAppliedScreenshot");
    }

    @Test(dependsOnMethods = "applyDiscount")
    public void confirmPurchase() throws InterruptedException {
        scroll.scrollDown(500);
        Thread.sleep(3000);
        dashboardPage.clickConfirmPurchase();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "PurchaseConfirmedScreenshot");
    }

    @Test(dependsOnMethods = "confirmPurchase")
    public void viewInvoice() throws InterruptedException {
        dashboardPage.clickViewInvoice();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "InvoiceHistoryScreenshot");
    }

    @Test(dependsOnMethods = "viewInvoice")
    public void viewInvoiceDetails() throws InterruptedException {
        scroll.scrollUp(200);
        dashboardPage.clickViewOnInvoice();
        Thread.sleep(3000);
        takeScreenshots.takeSnapShots(driver, "InvoiceDetailsScreenshot");
    }

    @AfterTest
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}