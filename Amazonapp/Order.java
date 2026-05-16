package Amazonapp;
import java.time.LocalDateTime;

public class Order {

    String orderId;
    String customerId;
    String productId;
    int quantity;
    double amount;
    String status;
    String paymentMode;
    String city;
    LocalDateTime date;

    public Order(String orderId, String customerId, String productId,
                 int quantity, double amount,
                 String status, String paymentMode, String city) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.amount = amount;
        this.status = status;
        this.paymentMode = paymentMode;
        this.city = city;
        this.date = LocalDateTime.now();
    }
}
