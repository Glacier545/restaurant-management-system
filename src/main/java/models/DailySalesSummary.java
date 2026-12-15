package models;

import java.time.LocalDate;
import java.util.List;

public class DailySalesSummary {

    private LocalDate date;
    private double totalSales;
    private int totalOrders;

    public DailySalesSummary(LocalDate date, List<Order> orders) {
        this.date = date;
        this.totalSales = 0;
        this.totalOrders = 0;

        for(Order order : orders) {
            if(!order.getOrderDate().equals(date)) continue;
            if(order.getPreparationStatus() == OrderStatus.CANCELLED) continue;

            totalOrders++;
            totalSales += order.computeTotalPrice();
        }
    }

    public LocalDate getDate() {
        return date;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    @Override
    public String toString() {
        return String.format(
            "Daily Sales Summary | Date: %s | Orders: %d | Total Sales: PHP %.2f",
            date, totalOrders, totalSales
        );
    }
}
