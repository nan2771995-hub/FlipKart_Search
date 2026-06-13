package wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

public class Wrappers {
    WebDriver driver;
    WebDriverWait wait;
        public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }
    public void performsafeClick(By locator){
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(locator));
        elem.click();
    }
    public void enterTextToInputField(By locator, String text){
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(locator));
        elem.click();
        elem.sendKeys(text);

    }
    public void waitUntilFieldIsVisible(By locator){
        WebElement elem = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public String getTextFromElement(By locator){
        WebElement elem = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String text = elem.getText();
        return text;
    }
    public boolean waitUntilElementTextChanges(By locator, String oldText){
        try{
            wait.until(driver->
            {
                String NewNumberOfProducts = driver.findElement(locator).getText().split("Showing ")[1].split(" of")[0];
                return !NewNumberOfProducts.equals(oldText);
            });
            return true;
        }catch (TimeoutException e){
            return false;
        }        
    }
}
