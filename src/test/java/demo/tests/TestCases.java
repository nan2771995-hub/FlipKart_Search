package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;


import wrappers.Wrappers; 
import pages.HomePage;
import base.BaseTest;
import pages.SearchResultsPage;
import pages.LoginPage;
import utils.ProductUtils;
import models.Product;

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
        searchResultsPage.sortProductsByPopularity();
        int totalNumberOfProducts = searchResultsPage.findNumberOfProducts();
        searchResultsPage.filterProductsWithRatingGreaterThanOrEqualToFour();
        int NumberOfProductsWithRatingGreaterThanOrEqualToFour = searchResultsPage.findNumberOfProducts();
        int countOfProdctsWithRatingLessThanOrEqualToFour = totalNumberOfProducts - NumberOfProductsWithRatingGreaterThanOrEqualToFour;
        System.out.println("Count of products with rating less than or equal to 4 is: " + countOfProdctsWithRatingLessThanOrEqualToFour);
        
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
        searchResultsPage.filterProductsWithDiscountPercentageTenAndMore();
        searchResultsPage.findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeenFromAllPages();
        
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
        List<Product> products = searchResultsPage.getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcountFromAllPages();
        ProductUtils.sortProductListByReviewCountDescendingOrder(products);
        ProductUtils.printFirstFiveObjectsFromList(products);   
    }

     
    
}