package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;

import org.apache.commons.io.FileUtils;

public class ScreenshotUtils{
    public static void takeScreenshot(WebDriver driver, String screenshotType, String description){
        try {
            File theDir = new File("/screenshots");
            if (!theDir.exists()) {
                theDir.mkdirs();
            }
            String timestamp = java.time.LocalDateTime.now().toString().replace(":","-");
            String fileName = String.format("screenshot_%s_%s_%s.png", timestamp, screenshotType, description);
            TakesScreenshot scrShot = ((TakesScreenshot) driver);
            File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
            File DestFile = new File("screenshots/" + fileName);
            FileUtils.copyFile(SrcFile, DestFile);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}