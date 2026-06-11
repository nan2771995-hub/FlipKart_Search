package models;

/**
 * Model Class representing a product returned from flipkart search results.
 */
public class Product{
    private String title;
    private String imageUrl;
    private int numberOfReviews;

    public Product(String title, String imageUrl, int numberOfReviews){
        this.title = title;
        this.imageUrl = imageUrl;
        this.numberOfReviews = numberOfReviews;
    }
    public String getTitle(){
        return title;
    }
    public String getImageUrl(){
        return imageUrl;
    }
    public int getNumberOfReviews(){
        return numberOfReviews;
    }
}