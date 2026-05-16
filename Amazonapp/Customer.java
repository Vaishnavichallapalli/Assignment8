package Amazonapp;
public class Customer {

    String customerId;
    String name;
    String city;
    boolean isPrime;

    public Customer(String customerId, String name, String city, boolean isPrime) {
        this.customerId = customerId;
        this.name = name;
        this.city = city;
        this.isPrime = isPrime;
    }
}