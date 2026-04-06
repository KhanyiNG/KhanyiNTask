package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class TakeScreenshots {

    public void takeSnapShots(WebDriver driver, String fileName) {
        // Take screenshot and store as file format
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Define the destination file path
        String destFilePath = System.getProperty("user.dir") + "/screenshots/" + fileName + ".png";

        try {
            // Copy file to destination
            FileUtils.copyFile(srcFile, new File(destFilePath));
            System.out.println("Screenshot saved: " + destFilePath);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}
