package pages;

import java.util.List;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import wrappers.Wrappers;
import models.Product;

public class SearchResultsPage {
    private WebDriver driver;
    private Wrappers wrappers;
    public SearchResultsPage(WebDriver driver){
        this.driver=driver;
        this.wrappers = new Wrappers(driver);
    }

    //Locators for searchResult page
    By sortByPopularityTab = By.xpath("//div[text()='Popularity']");
    By productRating = By.cssSelector("span[id^='productRating_']");
    By appleProductLinks = By.xpath("//a[contains(@href, 'apple')]");
    By appleProductTitle = By.xpath(".//div[contains(@class,'RG5Slk')]");
    By offerPercentage = By.xpath(".//span[contains(text(),'% off')]");
    By ratingFourAndAboveFilterOption = By.xpath("//div[contains(text(),'4') and contains(text(), '& above')]");
    By selectedRatingFourAndAbove = By.xpath("//span[text()='Filters']/ancestor::section//div[contains(text(),'4') and contains(text(), '& above')]");
    By coffeeMugProductCards = By.xpath("//div[contains(@data-id,'MUG')]");
    By mugProductImageLink = By.xpath("//a[contains(@class,'GnxRXv')]");
    By mugProductTitle = By.xpath("//a[contains(@class,'pIpigb')]");
    By numberOfReviews = By.xpath("//span[contains(@id,'productRating_')]/following-sibling::span");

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
     * Wait until the sorting action is completed.
     */
    public void sortProductsByPopularity(String actualAttributeName, String expectedAttributeName){
        wrappers.performsafeClick(this.sortByPopularityTab);
        wrappers.waitUntilAttributeContains(sortByPopularityTab, actualAttributeName, expectedAttributeName);
    }

    /**
     * Counts products having a Rating greater than or equal to 4.
     */
    public int findCountOfProductsWithRatingGreaterThanOrEqualToFour(){
        List<WebElement> productRatingElements = driver.findElements(this.productRating);
        int count =0;
        for(WebElement productRatingElement : productRatingElements){
            if(productRatingElement.getText().contains("4.") || productRatingElement.getText().contains("5")){
                count++;
            }
        }
        return count;
    }

    /**
     * Find products having discount percentage as >=17, and 
     * print product Title and discount percentage
     */
    public void findProductsWithDiscountPercentageGreaterThanOrEqualToSeventeen(){
        List<WebElement> appleProductLinkElements = driver.findElements(this.appleProductLinks);
        for(WebElement appleProductLinkElement : appleProductLinkElements){
            List<WebElement> offerElements = appleProductLinkElement.findElements(this.offerPercentage);
            if(!offerElements.isEmpty()){
                String offerText = offerElements.get(0).getText();
                int offerValue = Integer.parseInt(offerText.replaceAll("[^0-9]", ""));
                if(offerValue>=17){
                    String titleText = appleProductLinkElement.findElement(this.appleProductTitle).getText();
                    System.out.println("Product Title: " + titleText);
                    System.out.println("Product " + titleText + " with discount greater than or equal to 17%: " + offerText);
                }
            }
        }
    }

    /**
     * Apply filter to filter the products having Rating >=4, and 
     * wait until filter is applied successfully.
     */
    public void filterProductsWithRatingGreaterThanOrEqualToFour(){
        wrappers.performsafeClick(this.ratingFourAndAboveFilterOption);
        wrappers.waitUntilFieldIsVisible(this.selectedRatingFourAndAbove);
    }

    /**
     * Extract Coffee Mug product list
     * with details such as Title, Image Url and Number of Reviews from search Results
     * 
     */
    public List<Product> getListOfCoffeeMugProductsWithTitleImageUrlAndReviewcount(){
        List<Product> productList = new ArrayList<>();
        List<WebElement> productCardElements = driver.findElements(this.coffeeMugProductCards);
        for(WebElement productCardElement : productCardElements){
            String title = productCardElement.findElement(this.mugProductTitle).getText();
            String imageUrl = productCardElement.findElement(this.mugProductImageLink).getAttribute("href");
            int numberOfReviews = Integer.parseInt(productCardElement.findElement(this.numberOfReviews).getText().replaceAll("[^0-9]", ""));
            Product product = new Product(title, imageUrl, numberOfReviews);
            productList.add(product);
        }
        return productList;
    }
}