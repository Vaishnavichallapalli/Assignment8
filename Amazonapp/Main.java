package Amazonapp;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
    	
        List<Product> products = Arrays.asList(
                new Product("P1", "iPhone 15", "Electronics", 70000, 5, "TechWorld", 4.6),
                new Product("P2", "Shirt", "Clothing", 2000, 3, "FashionHub", 4.4),
                new Product("P3", "Shoes", "Footwear", 3000, 2, "HomeEssentials", 4.7)
        );

        
        List<Order> orders = Arrays.asList(
                new Order("O1", "C1", "P1", 2, 140000, "DELIVERED", "CARD", "Mumbai"),
                new Order("O2", "C2", "P2", 3, 6000, "PLACED", "UPI", "Delhi"),
                new Order("O3", "C1", "P3", 1, 3000, "CANCELLED", "COD", "Mumbai"),
                new Order("O4", "C3", "P1", 1, 70000, "DELIVERED", "CARD", "Bangalore")
        );

        System.out.println("\n===== AMAZON ANALYTICS DASHBOARD =====\n");

        
        long totalOrders = orders.size();

        double revenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .mapToDouble(o -> o.amount)
                .sum();

        double avg = orders.stream()
                .mapToDouble(o -> o.amount)
                .average().orElse(0);

        long cancelled = orders.stream()
                .filter(o -> o.status.equals("CANCELLED"))
                .count();

        System.out.println("Total Orders: " + totalOrders);
        System.out.println("Revenue: " + revenue);
        System.out.println("Average Order: " + avg);
        System.out.println("Cancellation Rate: " + (cancelled * 100 / totalOrders) + "%");

        
        System.out.println("\nCategory Revenue:");

        Map<String, Double> categoryRevenue = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> products.stream()
                                .filter(p -> p.productId.equals(o.productId))
                                .findFirst().get().category,
                        Collectors.summingDouble(o -> o.amount)
                ));

        categoryRevenue.forEach((k, v) ->
                System.out.println(k + " -> " + v)
        );

       
        System.out.println("\nTop Customers:");

        Map<String, Double> customerMap = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.customerId,
                        Collectors.summingDouble(o -> o.amount)
                ));

        customerMap.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(3)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        
        System.out.println("\nTop Products:");

        Map<String, Integer> productMap = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.productId,
                        Collectors.summingInt(o -> o.quantity)
                ));

        productMap.forEach((k, v) ->
                System.out.println(k + " -> " + v + " units")
        );

        
        System.out.println("\nLow Stock:");

        products.stream()
                .filter(p -> p.stock < 10)
                .forEach(p -> System.out.println(p.productName + " -> " + p.stock));

        
        System.out.println("\nPayment Modes:");

        Map<String, Long> payment = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.paymentMode,
                        Collectors.counting()
                ));

        payment.forEach((k, v) -> System.out.println(k + " -> " + v));

        
        System.out.println("\nSeller Performance:");

        Map<String, Double> sellerMap = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> products.stream()
                                .filter(p -> p.productId.equals(o.productId))
                                .findFirst().get().seller,
                        Collectors.summingDouble(o -> o.amount)
                ));

        sellerMap.forEach((k, v) ->
                System.out.println(k + " -> " + v)
        );
    }
}