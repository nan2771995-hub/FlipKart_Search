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
import java.time.Duration;

public class Wrappers {
    WebDriver driver;
    WebDriverWait wait;
        public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    public void waitUntilAttributeContains(By locator, String actualAttributeName, String expectedAttributeName){
        wait.until(ExpectedConditions.attributeContains(locator, actualAttributeName, expectedAttributeName));
    }
}
