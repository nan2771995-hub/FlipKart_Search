package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import wrappers.Wrappers;

public class LoginPage {
    WebDriver driver;
    Wrappers wrappers;
    public LoginPage(WebDriver driver){
        this.driver=driver;
        this.wrappers = new Wrappers(driver);
    }

    //Login page locators
    By LoginPageTitle = By.xpath("//p[text()='Get access to your Orders, Wishlist and Recommendations']/preceding-sibling::span");
    By closeButton = By.cssSelector("span[role='button']");

    /**
     * Checks if Login popup is present, and 
     * closes Login popup
     */
    public void closeLoginPopupIfPresent(){
        wrappers.waitUntilFieldIsVisible(this.LoginPageTitle);
        wrappers.performsafeClick(this.closeButton);
    }
    
}