package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


import wrappers.Wrappers; 
import pages.HomePage;
import base.BaseTest;
import pages.SearchResultsPage;
import pages.LoginPage;
import utils.ProductUtils;
import models.Product;
import utils.DriverManager;

/**
 * TestNG test suite covering flipkart search scenarios:
 * 1.Washing Machine Ratings
 * 2.iphone discounts
 * 3.Coffee Mug reviews
 */

public class TestCases extends BaseTest {

    /**
     * Verifies the Count of Washing Machines having Rating >=4
     */
    @Test
    public void testCase01() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        launchApplication();
        Boolean status = homePage.confirmPageLoaded("flipkart");
        Assert.assertTrue(status, "Home page did not load successfully");
        loginPage.closeLoginPopupIfPresent();

        homePage.searchForProduct("Washing Machine");
        searchResultsPage.waitUntilPageLoaded("Washing Machine");
        searchResultsPage.sortProductsByPopularity("class", "dKeN6y");
        int countOfProdctsWithRatingGreaterThanOrEqualToFour = searchResultsPage.findCountOfProductsWithRatingGreaterThanOrEqualToFour();
        System.out.println("Count of products with rating greater than or equal to 4 is: " + countOfProdctsWithRatingGreaterThanOrEqualToFour);
        
    }

    /**
     * Prints iPhone products having discount >=17%
     */
    @Test
    public void testCase02() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        
        launchApplication();
        Boolean status = homePage.confirmPageLoaded("flipkart");
        Assert.assertTrue(status, "Home page did not load successfully");
        homePage.searchForProduct("iPhone");
        searchResultsPage.waitUntilPageLoaded("iPhone");
        searchResultsPage.findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeen();
        
    }

    /**
     * Retrieves Coffee Mug products with Title, Image Url and Review count,
     * Sorts them by Review Count,
     * Print top 5 results
     */
    @Test
    public void testCase03() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        
        launchApplication();
        Boolean status = homePage.confirmPageLoaded("flipkart");
        Assert.assertTrue(status, "Home page did not load successfully");
        homePage.searchForProduct("Coffee Mug");
        searchResultsPage.waitUntilPageLoaded("Coffee Mug");
        searchResultsPage.filterProductsWithRatingGreaterThanOrEqualToFour();
        List<Product> products = searchResultsPage.getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcount();
        ProductUtils.sortProductListByReviewCountDescendingOrder(products);
        ProductUtils.printFirstFiveObjectsFromList(products);   
    }

     
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}