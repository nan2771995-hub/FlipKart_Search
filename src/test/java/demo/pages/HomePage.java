package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import wrappers.Wrappers;

public class HomePage{
    private WebDriver driver;
    private Wrappers wrappers;
    public HomePage(WebDriver driver){
        this.driver=driver;
        this.wrappers = new Wrappers(driver);
    }
    
    //searchResult page locators
    By searchBar = By.xpath("//form[@action='/search']//input[@title='Search for Products, Brands and More']");
    By searchButton = By.xpath("//form[@action='/search']//button[@title='Search for Products, Brands and More']");

    //Dynamic locator template used to verify search input
    String searchBarWithValueXpath = "//form[@action='/search']//input[@value='<productName>']";

    /**
     * Searches for the specified product
     */
    public void searchForProduct(String productName){
        wrappers.enterTextToInputField(this.searchBar, productName);
        String searchBarWithValue = searchBarWithValueXpath.replace("<productName>", productName);
        By searchBarWithValueElement = By.xpath(searchBarWithValue);
        //wait until the entered search text is reflected in the searchbox
        wrappers.waitUntilFieldIsVisible(searchBarWithValueElement);
        //click search button
        wrappers.performsafeClick(this.searchButton);
    }

    /**
     * Verifies that the flipkart home page is loaded successfully.
     */
    public Boolean confirmPageLoaded(String expectedUrlSubstring){
        String currentUrl = driver.getCurrentUrl();
        Boolean isPageLoaded = currentUrl.contains(expectedUrlSubstring);
        return isPageLoaded;
    }
}