package pages;

import java.util.List;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import wrappers.Wrappers;
import models.Product;

public class SearchResultsPage{
    private WebDriver driver;
    private Wrappers wrappers;
    public SearchResultsPage(WebDriver driver){
        this.driver=driver;
        this.wrappers = new Wrappers(driver);
    }

    //Locators for searchResult page
    By sortByPopularityTab = By.xpath("//div[text()='Popularity']");
    By sortAppliedPopularityTab = By.xpath("//div[contains(@class,'dKeN6y') and text()='Popularity']");
    By numberofProducts = By.xpath("//span[contains(text(),'Showing')]");
    By ratingFourAndAboveFilterOption = By.xpath("//div[contains(text(),'4') and contains(text(), '& above')]");
    By appliedFilterRatingFourAndAbove = By.xpath("//span[text()='Filters']/ancestor::section//div[contains(text(),'4') and contains(text(), '& above')]");
    By discountPercentTenAndAboveFilterOption = By.xpath("//div[text()='10% or more']");
    By appliedFilterDiscountPercentTenAndAbove = By.xpath("//span[text()='Filters']/ancestor::section//div[text()='10% or more']");
    By productCards = By.xpath("//div[@data-id]");
    By productLinks = By.xpath(".//a");
    By productImageLink = By.xpath(".//img[@alt]");
    By numberOfReviews = By.xpath(".//span[contains(@id,'productRating_')]/following-sibling::span");
    By offerPercentage = By.xpath(".//span[contains(text(),'% off')]");
    By nextButton = By.xpath("//span[text()='Next']");

    //Dynamic locator template used to verify search results
    String searchResultHeadingXpath = "//span[contains(text(),'Showing')]/span[text()='<productName>']";

    /**
     * Waits until the searchResults page is loaded, for the specified product
     */
    public void waitUntilPageLoaded(String productName){
        String searchResultHeading = searchResultHeadingXpath.replace("<productName>", productName);
        By searchResultHeadingElement = By.xpath(searchResultHeading);
        wrappers.waitUntilFieldIsVisible(searchResultHeadingElement);
    }

    /**
     * Sorts the displayed products by Popularity, and
     * wait until sort is applied.
     */
    public void sortProductsByPopularity(){
        wrappers.performsafeClick(this.sortByPopularityTab);
        wrappers.waitUntilFieldIsVisible(this.sortAppliedPopularityTab);
    }

    /**
     * Counts products having a Rating less than or equal to 4.
     */
    public int findNumberOfProducts(){
        String NumberOfProductsText = wrappers.getTextFromElement(this.numberofProducts);
        int NumberOfProducts = Integer.parseInt(NumberOfProductsText.split("of ")[1].split(" results")[0]);
        return NumberOfProducts;
    }

    /**
     * Find products having discount percentage as >=17, and 
     * print product Title and discount percentage from current page
     */
    public void findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeenFromCurrentPage(){
        int count = driver.findElements(this.productCards).size();
        int i=0;
        while(true){
            List<WebElement> productCardElements = driver.findElements(this.productCards);
            if(i>= productCardElements.size()){
                break;
            }
            try{
                WebElement productCardElement = productCardElements.get(i);
                List<WebElement> offerElements = productCardElement.findElements(this.offerPercentage);
                if(!offerElements.isEmpty()){
                    String offerText = offerElements.get(0).getText();
                    int offerValue = Integer.parseInt(offerText.replaceAll("[^0-9]", ""));
                    if(offerValue>=17){
                        String titleText = productCardElement.findElement(this.productImageLink).getAttribute("alt");
                        System.out.println("Product with discount greater than or equal to 17% is: " + titleText + " and Discount percentage is: " + offerText);
                    }
                }
                i++;
            }catch(StaleElementReferenceException e){
                continue;
            }
        }
    }

    /**
     * Iterates through all search result pages, and 
     * print product Title and discount percentage of products,
     * having a discount greater than or equal to 17%.
     */
    public void findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeenFromAllPages(){
        while(true){
            findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeenFromCurrentPage();
            if(driver.findElements(this.nextButton).isEmpty()){
                break;
            }
            wrappers.performsafeClick(this.nextButton);
        }
    }

    /**
     * Apply filter to filter the products having Rating >=4, and 
     * wait until filter is applied successfully.
     */
    public void filterProductsWithRatingGreaterThanOrEqualToFour(){
        wrappers.performsafeClick(this.ratingFourAndAboveFilterOption);
        wrappers.waitUntilFieldIsVisible(this.appliedFilterRatingFourAndAbove);
    }

    /**
     * Apply filter to filter the products having discount '10% and More', and 
     * wait until filter is applied successfully.
     */
    public void filterProductsWithDiscountPercentageTenAndMore(){
        wrappers.performsafeClick(this.discountPercentTenAndAboveFilterOption);
        wrappers.waitUntilFieldIsVisible(this.appliedFilterDiscountPercentTenAndAbove);
    }

    /**
     * Extract Coffee Mug product list
     * with details such as Title, Image Url and Number of Reviews from search Results
     */
    public List<Product> getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcountFromCurrentPage(){
        List<Product> productList = new ArrayList<>();
        int i =0;
        while(true){
            List<WebElement> productCardElements = driver.findElements(this.productCards);
            if(i>=productCardElements.size()){
                break;
            }
            try{    
                WebElement productCardElement = productCardElements.get(i);
                String title = productCardElement.findElement(this.productImageLink).getAttribute("alt");
                String imageUrl = productCardElement.findElement(this.productImageLink).getAttribute("src");
                int numberOfReviews = Integer.parseInt(productCardElement.findElement(this.numberOfReviews).getText().replaceAll("[^0-9]", ""));
                Product product = new Product(title, imageUrl, numberOfReviews);
                productList.add(product);

                i++;
            }catch(StaleElementReferenceException e){
                continue;
            }
        }
        return productList;
    }

    /**
     * Iterates through all search result pages, and
     * extract Coffee Mug product list
     * with details such as Title, Image Url and Number of Reviews.
     */
    public List<Product> getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcountFromAllPages(){
        List<Product> productList = new ArrayList<>();
        while(true){
            String numberOfProductsTextBeforeClickingNextButton = wrappers.getTextFromElement(this.numberofProducts);
            String numberOfProductsBeforeClickingNextButton = numberOfProductsTextBeforeClickingNextButton.split("Showing ")[1].split(" of")[0];
            productList.addAll(getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcountFromCurrentPage());
            if(driver.findElements(this.nextButton).isEmpty()){
                break;
            }
            wrappers.performsafeClick(this.nextButton);
            boolean pageChanged = wrappers.waitUntilElementTextChanges(this.numberofProducts,numberOfProductsBeforeClickingNextButton);
            if(!pageChanged){
                break;
            }
        }
        return productList;

    }
}