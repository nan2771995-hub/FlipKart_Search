package utils;
import models.Product;
import java.util.*;
public class ProductUtils{
    public static void printFirstFiveObjectsFromList(List<Product> products){
        products.stream().limit(5).forEach(product->{
            System.out.println("Title: "+ product.getTitle());
            System.out.println("ImageUrl: "+ product.getImageUrl());
        });
        }

    public static void sortProductListByReviewCountDescendingOrder(List<Product> products){
        products.sort(Comparator.comparingInt(Product::getNumberOfReviews).reversed());
    }
}