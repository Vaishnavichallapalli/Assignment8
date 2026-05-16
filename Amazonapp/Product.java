package Amazonapp;
public class Product {

    String productId;
    String productName;
    String category;
    double price;
    int stock;
    String seller;
    double rating;

    public Product(String productId, String productName, String category,
                   double price, int stock, String seller, double rating) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.seller = seller;
        this.rating = rating;
    }
}