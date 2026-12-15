package models;

import java.time.LocalDate;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class DailyOrderSummary {

    private LocalDate date;
    private int totalOrders;
    private String bestSeller;
    private int totalItemsSold;

    public DailyOrderSummary(LocalDate date, List<Order> orders) {
        this.date = date;
        this.totalOrders = 0;
        this.bestSeller = "No sales";
        this.totalItemsSold = 0;

        Map<String, Integer> itemCounts = new HashMap<>();

        for(Order order : orders) {
            if(!date.equals(order.getOrderDate())) continue;
            if(order.getPreparationStatus() == OrderStatus.CANCELLED) continue;

            totalOrders++;

            for(OrderItem item : order.getItemsOrdered()) {
                String foodName = item.getFood().getFoodName();
                int quantity = item.getQuantity();

                itemCounts.put(
                    foodName,
                    itemCounts.getOrDefault(foodName, 0) + quantity
                );
                totalItemsSold += quantity;
            }
        }

        int highestQuantity = 0;
        for(Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            if(entry.getValue() > highestQuantity) {
                highestQuantity = entry.getValue();
                bestSeller = entry.getKey();
            }
        }
    }

    public LocalDate getDate() {
        return date;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public String getBestSeller() {
        return bestSeller;
    }

    public int getTotalItemsSold() {
        return totalItemsSold;
    }

    @Override
    public String toString() {
        return String.format(
            "Daily Order Summary | Date: %s | Orders: %d | Items Sold: %d | Bestseller: %s",
            date, totalOrders, totalItemsSold, bestSeller
        );
    }
}
