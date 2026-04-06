package Pages;

// It will contain methods and elements specific to the Dashboard Page.

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;


// It will contain methods and elements specific to the Dashboard Page
    public class DashboardPage {

    WebDriver driver;

        public DashboardPage(WebDriver driver) {
            this.driver = driver;
        }

        @FindBy(xpath = "//*[@id=\"app-main-content\"]/section/div[1]/h2")
        WebElement welcomeMessage;

        @FindBy(xpath = "//*[contains(text(),'Learn')]")
        WebElement learnTab;

        @FindBy(xpath = "//*[contains(text(),'Learning Materials')]")
        WebElement learningMaterialsTab;

        @FindBy(xpath = "//*[contains(text(),'Web Automation Advance')]")
        WebElement webAutomationAdvanceTab;

        @FindBy(xpath = "//summary[contains(text(),'Inventory Form Requirements')]")
        WebElement IFormRequirements;

        @FindBy(xpath = "//*[contains(text(),'Select Device Type')]/following::select[1]")
        WebElement DeviceDropdown;

        @FindBy(xpath = "//*[contains(text(),'Select Brand')]/following::select[1]")
        WebElement BrandDropdown;

        @FindBy(xpath = "//input[@name='storage' and @value='128GB']")
        WebElement StorageDropdown;

        @FindBy(xpath = "//*[contains(text(),'Select Color')]/following::select[1]")
        WebElement ColorDropdown;

        @FindBy(xpath = "//label[contains(text(),'Quantity:')]/following::input[1]")
        public WebElement QuantityField;

        @FindBy(id = "address")
        WebElement AddressField;

        @FindBy(xpath = "//button[contains(text(),'Next')]")
        WebElement NextButton;

        @FindBy(xpath = "//input[@value='express']")
        WebElement expressShippingCheckbox;

        @FindBy(xpath = "//input[@value='1yr']")
        WebElement warrantyCheckbox;

        @FindBy(id = "discount-code")
        WebElement discountCodeField;

        @FindBy(id = "apply-discount-btn")
        WebElement applyDiscountButton;

        @FindBy(id = "purchase-device-btn")
        WebElement confirmPurchaseButton;

        @FindBy(id = "view-history-btn")
        WebElement viewInvoiceButton;

        @FindBy(xpath = "//button[starts-with(@id, 'view-invoice-INV-')]")
        WebElement viewOnInvoiceButton;


    public String getWelcomeMessage() {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(welcomeMessage));
            return welcomeMessage.getText();
        }

        public void clickLearnTab() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(learnTab));
            learnTab.click();
        }

        public void clickLearningMaterialsTab() {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(learningMaterialsTab));
            learningMaterialsTab.click();
        }

        public void clickWebAutomationAdvanceTab() {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(webAutomationAdvanceTab));
            webAutomationAdvanceTab.click();
        }

        public void clickIFormRequirements() {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(IFormRequirements));
            IFormRequirements.click();
        }

        public void selectDeviceType(String device) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(DeviceDropdown));
            DeviceDropdown.click();
            WebElement deviceOption = driver.findElement(By.xpath("//option[contains(text(),'" + device + "')]"));
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(deviceOption));
            deviceOption.click();
        }

        public void selectBrand(String brand) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(BrandDropdown));
            BrandDropdown.click();
            WebElement brandOption = driver.findElement(By.xpath("//option[contains(text(),'" + brand + "')]"));
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(brandOption));
            brandOption.click();
        }

        public void selectStorage(String storage) {
            WebElement storageOption = driver.findElement(By.xpath("//input[@name='storage' and @value='" + storage + "']"));
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(storageOption));
            storageOption.click();
        }

        public void selectColor(String color) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(ColorDropdown));
            ColorDropdown.click();
            WebElement colorOption = driver.findElement(By.xpath("//option[contains(text(),'" + color + "')]"));
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(colorOption));
            colorOption.click();
        }


        public void QuantityField(String quantity) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable((By) QuantityField));
            QuantityField.clear();
            QuantityField.sendKeys(quantity);
        }

        public void AddressField(String name) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(AddressField));
            AddressField.clear();
            AddressField.sendKeys(name);
        }

        public void clickNextButton() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(NextButton));
            NextButton.click();
        }

        public void selectExpressShipping() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(expressShippingCheckbox));
            expressShippingCheckbox.click();
        }

        public void selectWarranty() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(warrantyCheckbox));
            warrantyCheckbox.click();
        }

        public void applyDiscountCode(String code) {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(discountCodeField));
            discountCodeField.sendKeys(code);
            applyDiscountButton.click();
        }

        public void clickConfirmPurchase() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(confirmPurchaseButton));
            confirmPurchaseButton.click();
        }

        public void clickViewInvoice() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(viewInvoiceButton));
            viewInvoiceButton.click();
        }

        public void clickViewOnInvoice() {
            new WebDriverWait(driver, Duration.ofSeconds(50)).until(elementToBeClickable(viewOnInvoiceButton));
            viewOnInvoiceButton.click();
        }

}


